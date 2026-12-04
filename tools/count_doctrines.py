import os, re, unicodedata, json, io
import pymupdf

D = r"C:\Users\pro\Documents\dev opencode\Geomancie\geomancie\doc pdf"
MARKS = set("\u064b\u064c\u064d\u064e\u064f\u0650\u0651\u0652\u0653\u0654\u0670")

def norm(t):
    t = "".join(c for c in t if c not in MARKS and not unicodedata.combining(c))
    return re.sub(r"[\s\u0640]+", "", t)

def any_in(t, keys): return any(k in t for k in keys)

def patterns(t):
    return {
      "ELEMENT_FIRST_TWO": any_in(t, ["طبيعة", "سكذج", "طبائع", "نارية", "هوائية"]),
      "ELEMENT_EXTREMES": False,
      "MOTION_EXTREMES": (
        any_in(t, ["داخل", "داخلة"]) and any_in(t, ["خارج", "خارجة"]) and
        any_in(t, ["ثابت", "ثابتة"]) and re.search(r"من[قنم]لب|من[قنم]لبة", t) is not None
      ),
      "MOTION_QABD": "قبض" in t and any_in(t, ["داخل", "داخلة"]) and any_in(t, ["خارج", "خارجة"]),
      "MOTION_PALINDROME": "الثوابت" in t and any_in(t, ["الاشكال", "اربعة", "أربعة", "الاواخر"]),
    }

result = {}
for f in sorted(os.listdir(D)):
    if not f.lower().endswith(".pdf"): continue
    try: doc = pymupdf.open(os.path.join(D, f))
    except Exception: continue
    hits = {k: [] for k in ["ELEMENT_FIRST_TWO","ELEMENT_EXTREMES","MOTION_EXTREMES","MOTION_QABD","MOTION_PALINDROME"]}
    for i in range(doc.page_count):
        t = norm(doc[i].get_text())
        for variant in (t, t[::-1]):
            found = patterns(variant)
            for k, v in found.items():
                if v: hits[k].append(i+1)
    doc.close()
    for k, pages in hits.items():
        if pages: result.setdefault(k, {})[f] = sorted(set(pages))

summary = {}
for k in ["ELEMENT_FIRST_TWO","ELEMENT_EXTREMES","MOTION_EXTREMES","MOTION_QABD","MOTION_PALINDROME"]:
    books = result.get(k, {})
    summary[k] = {"books": len(books), "pages": sum(len(v) for v in books.values()), "detail": books}
    print(k, "books=", len(books), "pages=", sum(len(v) for v in books.values()))
    for f, pages in list(books.items())[:10]:
        print("   ", f[:50], pages[:12])
io.open(os.path.join(os.environ["TEMP"], "doctrine_counts2.json"), "w", encoding="utf-8").write(json.dumps(summary, ensure_ascii=False, indent=2))
