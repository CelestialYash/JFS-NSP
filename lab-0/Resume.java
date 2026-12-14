import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

/**
 * Resume application built with Java AWT.
 * Six sections, each in its own Panel. Only one panel is visible at a time;
 * Next / Back hide the current panel and show the next / previous one.
 *
 * Compile: javac Resume.java
 * Run:     java Resume      (keep photo.jpg in the same folder)
 */
public class Resume extends Frame {

    private static final Color BG       = new Color(245, 247, 250);
    private static final Color HEADER   = new Color(33, 52, 84);
    private static final Color ACCENT   = new Color(52, 101, 164);
    private static final Font  TITLE    = new Font("SansSerif", Font.BOLD, 24);
    private static final Font  HEADING  = new Font("SansSerif", Font.BOLD, 16);
    private static final Font  TEXT     = new Font("SansSerif", Font.PLAIN, 14);

    private final Panel[] panels = new Panel[6];
    private int current = 0;

    public Resume() {
        super("Resume - Yash Gupta");
        setBackground(BG);
        setResizable(false);

        // All pages sit inside this holder, so nothing is hidden under the window's title bar
        Panel holder = new Panel(null);
        holder.setPreferredSize(new Dimension(820, 640));
        add(holder, BorderLayout.CENTER);

        panels[0] = personalInfoPanel();
        panels[1] = careerObjectivePanel();
        panels[2] = educationPanel();
        panels[3] = projectsPanel();
        panels[4] = internshipPanel();
        panels[5] = achievementsPanel();

        for (int i = 0; i < panels.length; i++) {
            panels[i].setBounds(0, 0, 820, 640);
            panels[i].setVisible(i == 0);   // only the first panel is shown at start
            holder.add(panels[i]);
        }
        pack();   // window size = 820x640 content + title bar

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /* ---------- navigation ---------- */

    private void showPanel(int index) {
        panels[current].setVisible(false);  // close current panel
        current = index;
        panels[current].setVisible(true);   // open the new one
    }

    /** Adds Back / Next buttons depending on the panel position. */
    private void addNavButtons(Panel p, int index) {
        if (index > 0) {
            Button back = styledButton("<  Back");
            back.setBounds(40, 575, 120, 38);
            back.addActionListener(e -> showPanel(index - 1));
            p.add(back);
        }
        if (index < panels.length - 1) {
            Button next = styledButton("Next  >");
            next.setBounds(660, 575, 120, 38);
            next.addActionListener(e -> showPanel(index + 1));
            p.add(next);
        }
        Label page = new Label("Page " + (index + 1) + " of 6", Label.CENTER);
        page.setFont(TEXT);
        page.setForeground(Color.GRAY);
        page.setBounds(330, 581, 160, 26);
        p.add(page);
    }

    /* ---------- helpers ---------- */

    private Panel basePanel(String title, int index) {
        Panel p = new Panel(null);
        p.setBackground(BG);

        Panel header = new Panel(null);
        header.setBackground(HEADER);
        header.setBounds(0, 0, 820, 90);
        Label t = new Label(title);
        t.setFont(TITLE);
        t.setForeground(Color.WHITE);
        t.setBounds(40, 25, 740, 40);       // vertically centred with breathing room
        header.add(t);
        p.add(header);

        addNavButtons(p, index);
        return p;
    }

    private Button styledButton(String text) {
        Button b = new Button(text);
        b.setFont(HEADING);
        b.setBackground(Color.WHITE);
        b.setForeground(Color.BLACK);   // macOS ignores AWT button colours, so text must be dark
        return b;
    }

    /** Adds a "Field : value" row. Returns the next y position. */
    private int row(Panel p, String field, String value, int x, int y) {
        Label f = new Label(field);
        f.setFont(HEADING);
        f.setForeground(HEADER);
        f.setBounds(x, y, 150, 26);
        Label v = new Label(value);
        v.setFont(TEXT);
        v.setBounds(x + 155, y, 400, 26);   // ends at x=585, clear of the photo at x=610
        p.add(f);
        p.add(v);
        return y + 42;
    }

    /** Read-only, word-wrapped text area for longer content. */
    private TextArea textBlock(String text, int x, int y, int w, int h) {
        TextArea ta = new TextArea(text, 0, 0, TextArea.SCROLLBARS_VERTICAL_ONLY);
        ta.setEditable(false);
        ta.setFont(TEXT);
        ta.setBackground(Color.WHITE);
        ta.setBounds(x, y, w, h);
        return ta;
    }

    /* ---------- 1. Personal Information ---------- */

    private Panel personalInfoPanel() {
        Panel p = basePanel("1. Personal Information", 0);

        int y = 125;
        y = row(p, "Full Name", "Yash Gupta", 30, y);
        y = row(p, "Email", "yashgusikrai@gmail.com", 30, y);
        y = row(p, "Semester", "4th Semester", 30, y);
        y = row(p, "CGPA", "7.5 (till date)", 30, y);
        y = row(p, "LinkedIn", "linkedin.com/in/yash-gupta-293062380", 30, y);
        y = row(p, "GitHub", "github.com/CelestialYash", 30, y);

        PhotoCanvas photo = new PhotoCanvas("photo.jpg");
        photo.setBounds(610, 115, 165, 212);   // passport-size proportions (~3.5 : 4.5)
        p.add(photo);
        return p;
    }

    /* ---------- 2. Career Objective ---------- */

    private Panel careerObjectivePanel() {
        Panel p = basePanel("2. Career Objective", 1);

        int y = row(p, "Branch", "Computer Science & Engineering", 30, 120);

        Label obj = new Label("Objective");
        obj.setFont(HEADING);
        obj.setForeground(HEADER);
        obj.setBounds(30, y, 200, 26);
        p.add(obj);
        p.add(textBlock(
            "A Computer Science undergraduate passionate about building real-world, "
          + "full-stack and AI-driven applications. Seeking opportunities to apply my "
          + "skills in software development, problem solving and system design while "
          + "continuously learning and contributing to impactful projects.",
            30, y + 30, 740, 100));

        Label sk = new Label("Technical Skills");
        sk.setFont(HEADING);
        sk.setForeground(HEADER);
        sk.setBounds(30, y + 150, 200, 26);
        p.add(sk);
        p.add(textBlock(
            "Languages      : C / C++, Java, JavaScript\n"
          + "Core Subjects  : Data Structures & Algorithms, OOPs, DBMS\n"
          + "Design         : System Design\n"
          + "Others         : React, Spring Boot, Firebase, Git & GitHub",
            30, y + 180, 740, 110));
        return p;
    }

    /* ---------- 3. Education ---------- */

    private Panel educationPanel() {
        Panel p = basePanel("3. Education", 2);
        int y = 125;
        y = eduCard(p, "B.Tech - Computer Science & Engineering",
                "Currently in 4th Semester   |   CGPA: 7.5 (till date)", y);
        y = eduCard(p, "Class XII (Senior Secondary)",
                "Genis Public School   |   Percentage: 79.00%", y);
        eduCard(p, "Class X (Secondary)",
                "Genis Public School   |   Percentage: 82.00%", y);
        return p;
    }

    private int eduCard(Panel p, String title, String detail, int y) {
        Panel card = new Panel(null);
        card.setBackground(Color.WHITE);
        card.setBounds(30, y, 740, 100);
        Label t = new Label(title);
        t.setFont(HEADING);
        t.setForeground(HEADER);
        t.setBounds(20, 18, 700, 28);
        Label d = new Label(detail);
        d.setFont(TEXT);
        d.setBounds(20, 55, 700, 26);
        card.add(t);
        card.add(d);
        p.add(card);
        return y + 125;
    }

    /* ---------- 4. Projects ---------- */

    private Panel projectsPanel() {
        Panel p = basePanel("4. Projects", 3);
        String projects =
            "1. AnnSetu  -  Food Redistribution Platform\n"
          + "   Tech: React, Vite, Firebase (Firestore + Auth), Capacitor (Android), Leaflet\n"
          + "   Connects restaurants, hostels and caterers having surplus safe food with\n"
          + "   verified NGOs and volunteers. Features safety-window rules, reservations\n"
          + "   and QR-code based pickup confirmation.\n\n"
          + "2. ClaimChain  -  Blockchain Micro-Insurance Claims\n"
          + "   Tech: Solidity, Hardhat, React, Tailwind, Express, Tesseract OCR, CLIP (ONNX)\n"
          + "   Automated crop-insurance claim processing with multi-stage fraud and\n"
          + "   document verification; every claim state is sealed in a hash-chained\n"
          + "   smart-contract audit trail. (Built for SIH and HackIndia.)\n\n"
          + "3. Lexora  -  Legal Practice Management System\n"
          + "   Tech: Java 17, Spring Boot 3, Spring Security, JPA/Hibernate, JWT, React, MySQL\n"
          + "   Full-stack system for lawyers and clients: client & case management,\n"
          + "   appointments, hearings, document sharing and role-based access.\n\n"
          + "4. EarthLensAI\n"
          + "   Tech: TypeScript, Vite, Supabase, Cloudflare (Wrangler)\n"
          + "   AI-powered web application built on a Supabase backend.\n\n"
          + "5. Verdikt  -  Classroom Coding Evaluation Platform\n"
          + "   Tech: HTML5, CSS3, JavaScript, Firebase (Auth + Firestore)\n"
          + "   Browser-based platform where teachers create and manage coding\n"
          + "   assignments and students submit solutions, with separate teacher and\n"
          + "   student dashboards. (Built for HACKSAGON, a national-level hackathon.)\n";
        p.add(textBlock(projects, 30, 115, 740, 440));
        return p;
    }

    /* ---------- 5. Internship ---------- */

    private Panel internshipPanel() {
        Panel p = basePanel("5. Internship Details", 4);
        p.add(textBlock(
            "No internship completed yet.\n\n"
          + "Actively looking for internship opportunities in Software Development,\n"
          + "Full-Stack Web Development and Java Backend Development.",
            30, 125, 740, 150));
        return p;
    }

    /* ---------- 6. Achievements & Certifications ---------- */

    private Panel achievementsPanel() {
        Panel p = basePanel("6. Achievements & Certifications", 5);
        p.add(textBlock(
            "ACHIEVEMENTS\n"
          + "  * Finalist - HACKSAGON 2026, National Level Software & Hardware Hackathon\n"
          + "    (among 2100+ registered teams), ABV-IIITM Gwalior, IEEE Student Branch\n"
          + "    Team DEXTERS  |  Apr 2026\n"
          + "  * Participant - HackIndia Spark-12, Jaipur (North India Region), PIET\n"
          + "    Team MetaMashers  |  Sep 2026\n"
          + "  * Participant - TechnoTarang Hackathon 3.0, Poornima College of Engineering\n"
          + "    Apr 2026\n\n"
          + "CERTIFICATIONS\n"
          + "  * Red Hat Application Development I: Programming in Java EE (AD183)\n"
          + "    Red Hat  |  32 credit hours  |  Nov 2026\n"
          + "  * Python Programming with Red Hat (AD141)\n"
          + "    Red Hat  |  32 credit hours  |  Dec 2026\n"
          + "  * Software Engineering Job Simulation - JPMorgan Chase & Co. (Forage)\n"
          + "    Kafka, H2, REST API integration & controllers  |  Jun 2026\n"
          + "  * Technology Job Simulation - Deloitte (Forage)\n"
          + "    Coding, Development  |  Jun 2026\n"
          + "  * GenAI Powered Data Analytics Job Simulation - Tata (Forage)\n"
          + "    EDA, risk profiling, AI-based delinquency prediction  |  Jun 2026\n"
          + "  * Google Cloud Career Launchpad - Generative AI Leader Track\n"
          + "    Google Cloud  |  Mar 2026\n"
          + "  * Getting Started with Artificial Intelligence - IBM SkillsBuild  |  Jul 2026\n\n"
          + "WORKSHOPS & EVENTS\n"
          + "  * Salesforce Agentforce: AI-Powered CRM and Intelligent Automation\n"
          + "    Two-day workshop, PIET Jaipur  |  Aug 2026\n"
          + "  * Ignite with Microsoft Technologies - Microsoft Learn Student\n"
          + "    Ambassadors  |  Mar 2026\n",
            30, 115, 740, 440));
        return p;
    }

    /* ---------- Photo component ---------- */

    /** Lightweight component (not Canvas) so it paints reliably inside the stacked panels. */
    static class PhotoCanvas extends Component {
        private final String path;
        private BufferedImage original;   // full photo as loaded from disk
        private BufferedImage scaled;     // cropped + smoothly resized to the canvas size

        PhotoCanvas(String path) {
            this.path = path;
            try {
                // look next to Resume.class first, so it works whatever folder you run from
                URL url = Resume.class.getResource(path);
                original = (url != null) ? ImageIO.read(url) : ImageIO.read(new File(path));
            } catch (IOException e) {
                original = null;
            }
        }

        /** Crop to passport ratio and scale down with smooth filtering (no jagged lines). */
        private BufferedImage prepare(int w, int h) {
            int iw = original.getWidth(), ih = original.getHeight();
            double target = (double) w / h;
            int sw = iw, sh = (int) (iw / target);
            if (sh > ih) { sh = ih; sw = (int) (ih * target); }
            int sx = (iw - sw) / 2;
            BufferedImage img = original.getSubimage(sx, 0, sw, sh);

            // Shrink in steps of half (bilinear each time). This finishes immediately,
            // unlike getScaledInstance(), and keeps the photo sharp without jagged lines.
            int cw = sw, ch = sh;
            do {
                cw = Math.max(w, cw / 2);
                ch = Math.max(h, ch / 2);
                BufferedImage step = new BufferedImage(cw, ch, BufferedImage.TYPE_INT_RGB);
                Graphics2D g2 = step.createGraphics();
                g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                                    RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2.setRenderingHint(RenderingHints.KEY_RENDERING,
                                    RenderingHints.VALUE_RENDER_QUALITY);
                g2.drawImage(img, 0, 0, cw, ch, null);
                g2.dispose();
                img = step;
            } while (cw != w || ch != h);
            return img;
        }

        public void update(Graphics g) { paint(g); }   // skip the default clear -> no flicker

        public void paint(Graphics g) {
            int w = getWidth(), h = getHeight();
            if (w <= 0 || h <= 0) return;   // not laid out yet
            if (original != null) {
                if (scaled == null || scaled.getWidth() != w || scaled.getHeight() != h) {
                    scaled = prepare(w, h);
                }
                g.drawImage(scaled, 0, 0, this);
            } else {
                g.setColor(Color.LIGHT_GRAY);
                g.fillRect(0, 0, w, h);
                g.setColor(Color.DARK_GRAY);
                g.drawString(path + " not found", 20, h / 2);
            }
            g.setColor(HEADER);
            g.drawRect(0, 0, w - 1, h - 1);
        }
    }

    public static void main(String[] args) {
        new Resume();
    }
}
