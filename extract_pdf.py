import subprocess
import sys

subprocess.check_call([sys.executable, "-m", "pip", "install", "pypdf", "-q"])

import pypdf

pdf_path = r"C:\Users\nikador\AndroidStudioProjects\VEEGLAZAHZAKATSIYAL\sssss.pdf"
reader = pypdf.PdfReader(pdf_path)

for i, page in enumerate(reader.pages):
    text = page.extract_text()
    print(f"=== СТРАНИЦА {i+1} ===")
    print(text)
    print()
