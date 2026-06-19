from fpdf import FPDF

class InternshipReport(FPDF):
    def header(self):
        if self.page_no() > 1:
            self.set_font("Arial", "I", 8)
            self.cell(0, 10, "Upskill Campus Internship Report", 0, 1, "R")
            self.ln(5)
    def footer(self):
        self.set_y(-15)
        self.set_font("Arial", "I", 8)
        self.cell(0, 10, f"Page {self.page_no()}", 0, 0, "C")
    def section_title(self, title):
        self.set_font("Arial", "B", 14)
        self.set_fill_color(200, 220, 255)
        self.cell(0, 10, title, 0, 1, "L", fill=True)
        self.ln(4)
    def subsection_title(self, title):
        self.set_font("Arial", "B", 12)
        self.cell(0, 10, title, 0, 1, "L")
        self.ln(2)
    def body_text(self, text):
        self.set_font("Arial", "", 11)
        self.multi_cell(0, 7, text)
        self.ln(4)

def generate():
    with open("report_data.txt", "r") as f:
        data = dict(line.strip().split("=", 1) for line in f if "=" in line)

    pdf = InternshipReport()
    pdf.set_auto_page_break(auto=True, margin=15)
    
    pdf.add_page()
    pdf.set_font("Arial", "B", 24)
    pdf.ln(40)
    pdf.cell(0, 20, "INTERNSHIP PROJECT REPORT", 0, 1, "C")
    pdf.ln(10)
    pdf.set_font("Arial", "B", 18)
    pdf.cell(0, 15, f"Project: {data['PROJECT_NAME']}", 0, 1, "C")
    pdf.ln(30)
    pdf.set_font("Arial", "", 14)
    pdf.cell(0, 10, "Submitted as part of the internship program at:", 0, 1, "C")
    pdf.set_font("Arial", "B", 16)
    pdf.cell(0, 10, data['INTERNSHIP_ORG'], 0, 1, "C")
    pdf.ln(50)
    pdf.set_font("Arial", "", 12)
    pdf.cell(0, 10, f"Date: {data['DATE']}", 0, 1, "C")
    
    pdf.add_page()
    pdf.section_title("1. Introduction")
    pdf.body_text("The Food Delivery application is a comprehensive digital ecosystem designed to facilitate the seamless exchange of food services between restaurant providers and end-consumers. It digitizes the entire order-to-delivery lifecycle.")

    pdf.section_title("2. Problem Statement")
    pdf.set_font("Arial", "I", 11)
    pdf.multi_cell(0, 7, data['PROBLEM_STATEMENT'])
    pdf.ln(5)

    pdf.section_title("3. Project Objectives")
    objs = ["Role-based authentication system.", "Dynamic menu management system.", "Restaurant discovery module.", "Centralized Cart and Payment pipeline.", "Order management dashboard.", "Real-time tracking simulation."]
    for o in objs:
        pdf.set_font("Arial", "", 11)
        pdf.cell(0, 7, f"- {o}", 0, 1)
    pdf.ln(4)

    pdf.section_title("4. Technical Stack")
    pdf.subsection_title("Frontend")
    pdf.body_text("HTML5, CSS3, and Vanilla JavaScript (AJAX).")
    pdf.subsection_title("Backend")
    pdf.body_text("Java 17, Jakarta Servlet API 6.0, JDBC, and Apache Tomcat 10.")
    pdf.subsection_title("Database")
    pdf.body_text("MySQL relational database.")
    pdf.subsection_title("Tools")
    pdf.body_text("Maven for build automation. Development was carried out using IntelliJ IDEA and Visual Studio Code (VS Code).")

    pdf.section_title("5. System Design")
    pdf.subsection_title("Architecture")
    pdf.body_text("The application uses the Model-DAO-Controller pattern to ensure a clean separation of data, access logic, and request handling.")
    
    pdf.subsection_title("Database Schema")
    tabs = {"users": "Identity and roles.", "restaurants": "Business details.", "menu_items": "Food catalogs.", "orders": "Lifecycle tracking.", "order_items": "Order details.", "drivers": "Personnel tracking."}
    for t, d in tabs.items():
        pdf.set_font("Arial", "B", 11)
        pdf.cell(40, 7, f"- {t}:", 0, 0)
        pdf.set_font("Arial", "", 11)
        pdf.cell(0, 7, d, 0, 1)

    pdf.add_page()
    pdf.section_title("6. Implementation")
    pdf.subsection_title("Restaurant Module")
    pdf.body_text("Owners can manage menus via a dedicated dashboard using AJAX for real-time updates.")
    pdf.subsection_title("Consumer Module")
    pdf.body_text("Users can browse restaurants and use a unique, centralized Cart system persisted via localStorage.")
    pdf.subsection_title("Delivery Lifecycle")
    pdf.body_text("Orders are placed via a unique payment page, accepted by restaurants, and assigned to drivers with dynamic ETA tracking.")

    pdf.section_title("7. Conclusion")
    pdf.body_text("The application successfully bridges the gap between restaurants and consumers with a scalable architectural foundation.")

    pdf.output("Food_Delivery_Internship_Report.pdf")

if __name__ == "__main__":
    generate()
