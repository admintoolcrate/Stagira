#!/usr/bin/env python3
"""Checks that every quotation in Quotes.kt appears word for word in H. Rackham's
translation of the Nicomachean Ethics, in the book and chapter it cites, and
that the cited Bekker page is right.

    python3 tools/verify_quotes.py

Downloads the Perseus Digital Library text (CC BY-SA 4.0) from GitHub.
"""
import re
import sys
import urllib.request
import xml.etree.ElementTree as ET
from pathlib import Path

SOURCE = ("https://raw.githubusercontent.com/PerseusDL/canonical-greekLit/master/"
          "data/tlg0086/tlg010/tlg0086.tlg010.perseus-eng2.xml")
QUOTES = Path(__file__).resolve().parent.parent / "app/src/main/java/com/stagirite/ledger/data/Quotes.kt"
TEI = "{http://www.tei-c.org/ns/1.0}"
XML_BASE = "{http://www.w3.org/XML/1998/namespace}base"
ROMAN = {"I": 1, "II": 2, "III": 3, "IV": 4, "V": 5, "VI": 6, "VII": 7, "VIII": 8, "IX": 9, "X": 10}


def sections(root):
    """Yields (book.chapter.section, [(bekker page, text), ...]) with Rackham's notes removed."""
    page = None
    out = []

    def walk(el, pieces):
        nonlocal page
        tag = el.tag.replace(TEI, "")
        if tag == "note":
            pass
        elif tag == "milestone":
            if el.get("unit") == "page":
                page = el.get("n")
        elif tag == "div" and el.get("subtype") == "subsection":
            mine = []
            if el.text:
                mine.append((page, el.text))
            for child in el:
                walk(child, mine)
            out.append((el.get(XML_BASE).split(":")[-1] + "." + el.get("n"), mine))
        else:
            if el.text:
                pieces.append((page, el.text))
            for child in el:
                walk(child, pieces)
        if el.tail:
            pieces.append((page, el.tail))

    walk(root, [])
    return out


# Words that point back to text the reader can't see; a passage must not start with one
# (docs/family-look.md, "Quotations"). The same list as Lyceum's checker.
CONNECTIVES = ("and", "for", "hence", "similarly", "thus", "therefore", "also", "so", "still", "however",
               "yet", "further", "moreover", "but", "then", "that", "this is why")


def sentence_problems(t):
    """The family's whole-sentence rules: a capital first, a full stop last, no leading connective,
    "…" only in the middle, and no inverted commas of its own (the app adds them)."""
    t = t.strip()
    problems = []
    if t.startswith("…") or t.endswith("…"):
        problems.append('"…" only in the middle, never at the start or end')
    if not t[:1].isupper():
        problems.append("should start with a capital")
    if t[-1:] not in (".", "?", "!"):
        problems.append("should end with a full stop")
    first = re.match(r"[A-Za-z']+(?: is why)?", t)
    if first and first.group().lower() in CONNECTIVES:
        problems.append(f'starts with the connective "{first.group()}"; leave it off')
    if t[:1] in "\"'“‘" or t[-1:] in "\"'”’":
        problems.append("stored without its inverted commas; the app adds them")
    return problems


def find_pieces(haystack, pieces):
    """Where the first piece starts, if every piece is found in order; the first letter of a
    piece may differ in case (a passage that starts part way into a sentence is capitalised)."""
    start, pos = None, 0
    for piece in pieces:
        pattern = "[" + re.escape(piece[0].lower()) + re.escape(piece[0].upper()) + "]" + re.escape(piece[1:])
        m = re.compile(pattern).search(haystack, pos)
        if m is None:
            return None
        if start is None:
            start = m.start()
        pos = m.end()
    return start


def main():
    with urllib.request.urlopen(SOURCE) as response:
        root = ET.fromstring(response.read())
    secs = sections(root)
    src = QUOTES.read_text(encoding="utf-8")
    quotes = re.findall(r'Quote\(\s*((?:"(?:[^"\\]|\\.)*"\s*\+?\s*)+),\s*"([^"]+)"', src)
    failures = 0
    for parts, ref in quotes:
        raw = "".join(re.findall(r'"((?:[^"\\]|\\.)*)"', parts))
        # Read the string as Kotlin will: decode \uXXXX escapes.
        decoded = re.sub(r"\\u([0-9A-Fa-f]{4})", lambda m: chr(int(m.group(1), 16)), raw)
        shape = sentence_problems(decoded.replace('\\"', '"'))
        if shape:
            failures += 1
            print(f"FAIL  {ref}: not a whole sentence ({'; '.join(shape)}): {decoded[:60]}")
            continue
        text = decoded.strip("…")
        # A passage may start part way into a sentence (its first letter then capitalised), stop
        # early (ending on a full stop), and leave words out in the middle ("…"). Each piece must
        # appear word for word, in order, in one section.
        text = text[:-1] if text.endswith(".") else text
        pieces_q = [p.strip() for p in text.split("…") if p.strip()]
        book, rest = ref.split(".", 1)
        chapter, page = rest.split(", ")
        prefix = f"{ROMAN[book]}.{chapter}."
        found = None
        for name, pieces in secs:
            if not name.startswith(prefix):
                continue
            joined = ""
            starts = []
            for pg, piece in pieces:
                starts.append((len(joined), pg))
                joined += piece
            joined_norm = re.sub(r"\s+", " ", joined)
            at = find_pieces(joined_norm, pieces_q)
            if at is not None:
                # Page in force where the quotation starts.
                norm_starts = [(len(re.sub(r"\s+", " ", joined[:i])), pg) for i, pg in starts]
                found = (name, [pg for i, pg in norm_starts if i <= at][-1])
                break
        if found is None:
            failures += 1
            print(f"FAIL  {ref}: not found word for word: {text[:60]}")
        elif found[1] != page:
            failures += 1
            print(f"FAIL  {ref}: found in {found[0]} but on page {found[1]}")
        else:
            print(f"ok    {ref:14} {found[0]:8} {text[:60]}")
    print(f"{len(quotes) - failures}/{len(quotes)} verified")
    sys.exit(1 if failures or not quotes else 0)


if __name__ == "__main__":
    main()
