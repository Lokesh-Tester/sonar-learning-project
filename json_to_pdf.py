import json
from fpdf import FPDF

# Load JSON file
with open('report.json', 'r') as f:
    data = json.load(f)

pdf = FPDF()
pdf.add_page()
pdf.set_font("Arial", 'B', 16)
pdf.cell(0, 10, "SonarQube Project Report", ln=True, align="C")
pdf.ln(10)

pdf.set_font("Arial", '', 12)

# Assuming metrics are in data['component']['measures']
for measure in data.get('component', {}).get('measures', []):
    name = measure.get('metric', 'Unknown Metric')
    value = measure.get('value', 'N/A')
    pdf.cell(0, 8, f"{name}: {value}", ln=True)

# Save PDF
pdf.output("SonarQube_Report.pdf")
print("PDF Report Generated: SonarQube_Report.pdf")
