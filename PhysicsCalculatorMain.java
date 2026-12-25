import javax.swing.*;
import java.awt.*;

// ========== MAIN MENU ==========
class PhysicsCalculatorMain extends JFrame {
    public PhysicsCalculatorMain() {
        setTitle("Comprehensive Physics Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("COMPREHENSIVE PHYSICS CALCULATOR");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 25, 112));
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(title, gbc);

        String[] chapters = {
            "Equations of Motion", "Work, Power & Energy", "Force",
            "Current Electricity", "Machines", "Exit"
        };

        for (int i = 0; i < chapters.length; i++) {
            JButton btn = createStyledButton(chapters[i]);
            final int index = i;
            btn.addActionListener(e -> {
                switch(index) {
                    case 0: new EquationsOfMotion(); break;
                    case 1: new WorkPowerEnergy(); break;
                    case 2: new ForceCalculator(); break;
                    case 3: new CurrentElectricity(); break;
                    case 4: new MachinesCalculator(); break;
                    case 5: System.exit(0); break;
                }
            });
            gbc.gridy = i + 1;
            panel.add(btn, gbc);
        }

        add(panel);
        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setPreferredSize(new Dimension(350, 40));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PhysicsCalculatorMain::new);
    }
}

// ========== EQUATIONS OF MOTION ==========
class EquationsOfMotion extends JFrame {
    public EquationsOfMotion() {
        setTitle("Equations of Motion");
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Equations of Motion", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        contentPanel.setBackground(new Color(240, 248, 255));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        String[] equations = {
            "v = u + at",
            "s = ut + ½at²",
            "v² = u² + 2as",
            "s = (u + v)t/2"
        };

        for (int i = 0; i < equations.length; i++) {
            final int eqNum = i + 1;
            JButton btn = createStyledButton("Equation " + eqNum + ": " + equations[i]);
            btn.addActionListener(e -> showMotionDialog(eqNum));
            contentPanel.add(btn);
        }

        panel.add(contentPanel, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }

    private void showMotionDialog(int equation) {
        JDialog dialog = new JDialog(this, "Equation " + equation, true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField[] inputs = new JTextField[3];
        String[] varNames = {};
        String resultText = "";

        switch (equation) {
            case 1:
                varNames = new String[]{"Initial velocity (u) m/s", "Acceleration (a) m/s²", "Time (t) s"};
                resultText = "Find: Final velocity (v)";
                break;
            case 2:
                varNames = new String[]{"Initial velocity (u) m/s", "Time (t) s", "Acceleration (a) m/s²"};
                resultText = "Find: Displacement (s)";
                break;
            case 3:
                varNames = new String[]{"Initial velocity (u) m/s", "Acceleration (a) m/s²", "Displacement (s) m"};
                resultText = "Find: Final velocity (v)";
                break;
            case 4:
                varNames = new String[]{"Initial velocity (u) m/s", "Final velocity (v) m/s", "Time (t) s"};
                resultText = "Find: Displacement (s)";
                break;
        }

        for (int i = 0; i < 3; i++) {
            JLabel label = new JLabel(varNames[i] + ":");
            inputs[i] = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = i;
            gbc.gridwidth = 1;
            panel.add(label, gbc);

            gbc.gridx = 1;
            panel.add(inputs[i], gbc);
        }

        JLabel resultLabel = new JLabel(resultText);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(resultLabel, gbc);

        JLabel answerLabel = new JLabel("");
        answerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        answerLabel.setForeground(new Color(0, 100, 0));

        JButton calcButton = createStyledButton("Calculate");
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(calcButton, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(answerLabel, gbc);

        calcButton.addActionListener(e -> {
            try {
                double result;
                switch (equation) {
                    case 1: // v = u + at
                        double u1 = Double.parseDouble(inputs[0].getText());
                        double a1 = Double.parseDouble(inputs[1].getText());
                        double t1 = Double.parseDouble(inputs[2].getText());
                        result = u1 + a1 * t1;
                        answerLabel.setText("Final velocity (v) = " + String.format("%.2f", result) + " m/s");
                        break;
                    case 2: // s = ut + 0.5at²
                        double u2 = Double.parseDouble(inputs[0].getText());
                        double t2 = Double.parseDouble(inputs[1].getText());
                        double a2 = Double.parseDouble(inputs[2].getText());
                        result = u2 * t2 + 0.5 * a2 * t2 * t2;
                        answerLabel.setText("Displacement (s) = " + String.format("%.2f", result) + " m");
                        break;
                    case 3: // v² = u² + 2as
                        double u3 = Double.parseDouble(inputs[0].getText());
                        double a3 = Double.parseDouble(inputs[1].getText());
                        double s3 = Double.parseDouble(inputs[2].getText());
                        double vSquared = u3 * u3 + 2 * a3 * s3;
                        if (vSquared < 0) {
                            answerLabel.setText("Error: Negative value!");
                        } else {
                            result = Math.sqrt(vSquared);
                            answerLabel.setText("Final velocity (v) = ±" + String.format("%.2f", result) + " m/s");
                        }
                        break;
                    case 4: // s = (u + v)t/2
                        double u4 = Double.parseDouble(inputs[0].getText());
                        double v4 = Double.parseDouble(inputs[1].getText());
                        double t4 = Double.parseDouble(inputs[2].getText());
                        result = (u4 + v4) * t4 / 2;
                        answerLabel.setText("Displacement (s) = " + String.format("%.2f", result) + " m");
                        break;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setPreferredSize(new Dimension(350, 40));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}

// ========== WORK, POWER & ENERGY ==========
class WorkPowerEnergy extends JFrame {
    public WorkPowerEnergy() {
        setTitle("Work, Power & Energy");
        setSize(600, 550);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Work, Power & Energy", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(7, 1, 10, 10));
        contentPanel.setBackground(new Color(240, 248, 255));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        String[] formulas = {
            "Work (W = F × d × cosθ)",
            "Power (P = W / t)",
            "Kinetic Energy (KE = ½mv²)",
            "Potential Energy (PE = mgh)",
            "Mechanical Energy (ME = KE + PE)",
            "Work-Energy Theorem (W = ΔKE)",
            "Efficiency (η = Output/Input × 100)"
        };

        for (int i = 0; i < formulas.length; i++) {
            final int type = i + 1;
            JButton btn = createStyledButton(formulas[i]);
            btn.addActionListener(e -> showDialog(type));
            contentPanel.add(btn);
        }

        panel.add(contentPanel, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }

    private void showDialog(int type) {
        JDialog dialog = new JDialog(this, "Calculator", true);
        dialog.setSize(500, 420);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel result = new JLabel("");
        result.setFont(new Font("Arial", Font.BOLD, 16));
        result.setForeground(new Color(0, 100, 0));

        if (type == 1) { // Work W = F d cosθ
            JLabel f = new JLabel("Force (N):");
            JTextField fField = new JTextField(15);
            JLabel d = new JLabel("Displacement (m):");
            JTextField dField = new JTextField(15);
            JLabel theta = new JLabel("Angle θ (degrees):");
            JTextField thetaField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(f, gbc);
            gbc.gridx = 1; panel.add(fField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(d, gbc);
            gbc.gridx = 1; panel.add(dField, gbc);
            gbc.gridx = 0; gbc.gridy = 2; panel.add(theta, gbc);
            gbc.gridx = 1; panel.add(thetaField, gbc);

            JButton calc = createStyledButton("Calculate Work");
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double force = Double.parseDouble(fField.getText());
                    double disp = Double.parseDouble(dField.getText());
                    double angDeg = Double.parseDouble(thetaField.getText());
                    double angRad = Math.toRadians(angDeg);
                    double work = force * disp * Math.cos(angRad);
                    result.setText("Work = " + String.format("%.2f", work) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 2) { // Power
            JLabel w = new JLabel("Work (J):");
            JTextField wField = new JTextField(15);
            JLabel t = new JLabel("Time (s):");
            JTextField tField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(w, gbc);
            gbc.gridx = 1; panel.add(wField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(t, gbc);
            gbc.gridx = 1; panel.add(tField, gbc);

            JButton calc = createStyledButton("Calculate Power");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double work = Double.parseDouble(wField.getText());
                    double time = Double.parseDouble(tField.getText());
                    double power = work / time;
                    result.setText("Power = " + String.format("%.2f", power) + " W");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 3) { // KE
            JLabel m = new JLabel("Mass (kg):");
            JTextField mField = new JTextField(15);
            JLabel v = new JLabel("Velocity (m/s):");
            JTextField vField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(m, gbc);
            gbc.gridx = 1; panel.add(mField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(v, gbc);
            gbc.gridx = 1; panel.add(vField, gbc);

            JButton calc = createStyledButton("Calculate KE");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double mass = Double.parseDouble(mField.getText());
                    double vel = Double.parseDouble(vField.getText());
                    double ke = 0.5 * mass * vel * vel;
                    result.setText("Kinetic Energy = " + String.format("%.2f", ke) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 4) { // PE
            JLabel m = new JLabel("Mass (kg):");
            JTextField mField = new JTextField(15);
            JLabel h = new JLabel("Height (m):");
            JTextField hField = new JTextField(15);
            JLabel g = new JLabel("g (m/s²):");
            JTextField gField = new JTextField(15);
            gField.setText("9.8");

            gbc.gridx = 0; gbc.gridy = 0; panel.add(m, gbc);
            gbc.gridx = 1; panel.add(mField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(h, gbc);
            gbc.gridx = 1; panel.add(hField, gbc);
            gbc.gridx = 0; gbc.gridy = 2; panel.add(g, gbc);
            gbc.gridx = 1; panel.add(gField, gbc);

            JButton calc = createStyledButton("Calculate PE");
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double mass = Double.parseDouble(mField.getText());
                    double height = Double.parseDouble(hField.getText());
                    double gVal = Double.parseDouble(gField.getText());
                    double pe = mass * gVal * height;
                    result.setText("Potential Energy = " + String.format("%.2f", pe) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 5) { // ME = KE + PE
            JLabel keL = new JLabel("Kinetic Energy (J):");
            JTextField keField = new JTextField(15);
            JLabel peL = new JLabel("Potential Energy (J):");
            JTextField peField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(keL, gbc);
            gbc.gridx = 1; panel.add(keField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(peL, gbc);
            gbc.gridx = 1; panel.add(peField, gbc);

            JButton calc = createStyledButton("Calculate ME");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double keVal = Double.parseDouble(keField.getText());
                    double peVal = Double.parseDouble(peField.getText());
                    double me = keVal + peVal;
                    result.setText("Mechanical Energy = " + String.format("%.2f", me) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 6) { // W = ΔKE
            JLabel keiL = new JLabel("Initial KE (J):");
            JTextField keiField = new JTextField(15);
            JLabel kefL = new JLabel("Final KE (J):");
            JTextField kefField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(keiL, gbc);
            gbc.gridx = 1; panel.add(keiField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(kefL, gbc);
            gbc.gridx = 1; panel.add(kefField, gbc);

            JButton calc = createStyledButton("Calculate Work");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double kei = Double.parseDouble(keiField.getText());
                    double kef = Double.parseDouble(kefField.getText());
                    double w = kef - kei;
                    result.setText("Work done = " + String.format("%.2f", w) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 7) { // Efficiency
            JLabel outL = new JLabel("Output Energy/Power:");
            JTextField outField = new JTextField(15);
            JLabel inL = new JLabel("Input Energy/Power:");
            JTextField inField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(outL, gbc);
            gbc.gridx = 1; panel.add(outField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(inL, gbc);
            gbc.gridx = 1; panel.add(inField, gbc);

            JButton calc = createStyledButton("Calculate Efficiency");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double output = Double.parseDouble(outField.getText());
                    double input = Double.parseDouble(inField.getText());
                    double eff = (output / input) * 100;
                    result.setText("Efficiency = " + String.format("%.2f", eff) + " %");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setPreferredSize(new Dimension(350, 35));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}

// ========== FORCE CALCULATOR ==========
class ForceCalculator extends JFrame {
    public ForceCalculator() {
        setTitle("Force Calculator");
        setSize(600, 600);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Force Chapter", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(7, 1, 10, 10));
        contentPanel.setBackground(new Color(240, 248, 255));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        String[] formulas = {
            "Force (F = m × a)",
            "Weight (W = m × g)",
            "Momentum (p = m × v)",
            "Impulse (J = F × t)",
            "Pressure (P = F / A)",
            "Density (ρ = m / V)",
            "Torque (τ = F × d)"
        };

        for (int i = 0; i < formulas.length; i++) {
            final int type = i + 1;
            JButton btn = createStyledButton(formulas[i]);
            btn.addActionListener(e -> showDialog(type));
            contentPanel.add(btn);
        }

        panel.add(contentPanel, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }

    private void showDialog(int type) {
        JDialog dialog = new JDialog(this, "Calculator", true);
        dialog.setSize(500, 380);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel result = new JLabel("");
        result.setFont(new Font("Arial", Font.BOLD, 16));
        result.setForeground(new Color(0, 100, 0));

        if (type == 1) { // F = ma
            JLabel m = new JLabel("Mass (kg):");
            JTextField mField = new JTextField(15);
            JLabel a = new JLabel("Acceleration (m/s²):");
            JTextField aField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(m, gbc);
            gbc.gridx = 1; panel.add(mField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(a, gbc);
            gbc.gridx = 1; panel.add(aField, gbc);

            JButton calc = createStyledButton("Calculate Force");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double mass = Double.parseDouble(mField.getText());
                    double acc = Double.parseDouble(aField.getText());
                    double force = mass * acc;
                    result.setText("Force = " + String.format("%.2f", force) + " N");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 2) { // Weight W = mg
            JLabel m = new JLabel("Mass (kg):");
            JTextField mField = new JTextField(15);
            JLabel g = new JLabel("g (m/s²):");
            JTextField gField = new JTextField(15);
            gField.setText("9.8");

            gbc.gridx = 0; gbc.gridy = 0; panel.add(m, gbc);
            gbc.gridx = 1; panel.add(mField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(g, gbc);
            gbc.gridx = 1; panel.add(gField, gbc);

            JButton calc = createStyledButton("Calculate Weight");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double mass = Double.parseDouble(mField.getText());
                    double gVal = Double.parseDouble(gField.getText());
                    double weight = mass * gVal;
                    result.setText("Weight = " + String.format("%.2f", weight) + " N");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 3) { // Momentum
            JLabel m = new JLabel("Mass (kg):");
            JTextField mField = new JTextField(15);
            JLabel v = new JLabel("Velocity (m/s):");
            JTextField vField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(m, gbc);
            gbc.gridx = 1; panel.add(mField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(v, gbc);
            gbc.gridx = 1; panel.add(vField, gbc);

            JButton calc = createStyledButton("Calculate Momentum");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double mass = Double.parseDouble(mField.getText());
                    double vel = Double.parseDouble(vField.getText());
                    double momentum = mass * vel;
                    result.setText("Momentum = " + String.format("%.2f", momentum) + " kg·m/s");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 4) { // Impulse J = F t
            JLabel f = new JLabel("Force (N):");
            JTextField fField = new JTextField(15);
            JLabel t = new JLabel("Time (s):");
            JTextField tField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(f, gbc);
            gbc.gridx = 1; panel.add(fField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(t, gbc);
            gbc.gridx = 1; panel.add(tField, gbc);

            JButton calc = createStyledButton("Calculate Impulse");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double force = Double.parseDouble(fField.getText());
                    double time = Double.parseDouble(tField.getText());
                    double impulse = force * time;
                    result.setText("Impulse = " + String.format("%.2f", impulse) + " N·s");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 5) { // Pressure P = F / A
            JLabel f = new JLabel("Force (N):");
            JTextField fField = new JTextField(15);
            JLabel a = new JLabel("Area (m²):");
            JTextField aField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(f, gbc);
            gbc.gridx = 1; panel.add(fField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(a, gbc);
            gbc.gridx = 1; panel.add(aField, gbc);

            JButton calc = createStyledButton("Calculate Pressure");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double force = Double.parseDouble(fField.getText());
                    double area = Double.parseDouble(aField.getText());
                    double pressure = force / area;
                    result.setText("Pressure = " + String.format("%.2f", pressure) + " Pa");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 6) { // Density ρ = m / V
            JLabel m = new JLabel("Mass (kg):");
            JTextField mField = new JTextField(15);
            JLabel v = new JLabel("Volume (m³):");
            JTextField vField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(m, gbc);
            gbc.gridx = 1; panel.add(mField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(v, gbc);
            gbc.gridx = 1; panel.add(vField, gbc);

            JButton calc = createStyledButton("Calculate Density");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double mass = Double.parseDouble(mField.getText());
                    double vol = Double.parseDouble(vField.getText());
                    double density = mass / vol;
                    result.setText("Density = " + String.format("%.2f", density) + " kg/m³");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 7) { // Torque τ = F d
            JLabel f = new JLabel("Force (N):");
            JTextField fField = new JTextField(15);
            JLabel d = new JLabel("Perpendicular distance (m):");
            JTextField dField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(f, gbc);
            gbc.gridx = 1; panel.add(fField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(d, gbc);
            gbc.gridx = 1; panel.add(dField, gbc);

            JButton calc = createStyledButton("Calculate Torque");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double force = Double.parseDouble(fField.getText());
                    double dist = Double.parseDouble(dField.getText());
                    double torque = force * dist;
                    result.setText("Torque = " + String.format("%.2f", torque) + " N·m");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setPreferredSize(new Dimension(350, 35));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}

// ========== CURRENT ELECTRICITY ==========
class CurrentElectricity extends JFrame {
    public CurrentElectricity() {
        setTitle("Current Electricity");
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Current Electricity", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        contentPanel.setBackground(new Color(240, 248, 255));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        String[] formulas = {
            "Current (I = Q / t)",
            "Ohm's Law (V = I × R)",
            "Resistance (R = ρl / A)",
            "Series Resistance (Rtotal = R1 + R2 + ...)",
            "Parallel Resistance (1/R = 1/R1 + 1/R2 + ...)"
        };

        for (int i = 0; i < formulas.length; i++) {
            final int type = i + 1;
            JButton btn = createStyledButton(formulas[i]);
            btn.addActionListener(e -> showDialog(type));
            contentPanel.add(btn);
        }

        panel.add(contentPanel, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }

    private void showDialog(int type) {
        JDialog dialog = new JDialog(this, "Calculator", true);
        dialog.setSize(520, 420);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel result = new JLabel("");
        result.setFont(new Font("Arial", Font.BOLD, 16));
        result.setForeground(new Color(0, 100, 0));

        if (type == 1) { // I = Q/t
            JLabel qL = new JLabel("Charge Q (C):");
            JTextField qField = new JTextField(15);
            JLabel tL = new JLabel("Time t (s):");
            JTextField tField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(qL, gbc);
            gbc.gridx = 1; panel.add(qField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(tL, gbc);
            gbc.gridx = 1; panel.add(tField, gbc);

            JButton calc = createStyledButton("Calculate Current");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double q = Double.parseDouble(qField.getText());
                    double t = Double.parseDouble(tField.getText());
                    double i = q / t;
                    result.setText("Current = " + String.format("%.2f", i) + " A");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 2) { // Ohm's law V = I R
            JLabel iL = new JLabel("Current (A):");
            JTextField iField = new JTextField(15);
            JLabel rL = new JLabel("Resistance (Ω):");
            JTextField rField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(iL, gbc);
            gbc.gridx = 1; panel.add(iField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(rL, gbc);
            gbc.gridx = 1; panel.add(rField, gbc);

            JButton calc = createStyledButton("Calculate Voltage");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double current = Double.parseDouble(iField.getText());
                    double resistance = Double.parseDouble(rField.getText());
                    double voltage = current * resistance;
                    result.setText("Voltage = " + String.format("%.2f", voltage) + " V");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 3) { // R = ρ l / A
            JLabel rhoL = new JLabel("Resistivity ρ (Ω·m):");
            JTextField rhoField = new JTextField(15);
            JLabel lL = new JLabel("Length l (m):");
            JTextField lField = new JTextField(15);
            JLabel aL = new JLabel("Area A (m²):");
            JTextField aField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(rhoL, gbc);
            gbc.gridx = 1; panel.add(rhoField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(lL, gbc);
            gbc.gridx = 1; panel.add(lField, gbc);
            gbc.gridx = 0; gbc.gridy = 2; panel.add(aL, gbc);
            gbc.gridx = 1; panel.add(aField, gbc);

            JButton calc = createStyledButton("Calculate Resistance");
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double rho = Double.parseDouble(rhoField.getText());
                    double l = Double.parseDouble(lField.getText());
                    double a = Double.parseDouble(aField.getText());
                    double R = rho * l / a;
                    result.setText("Resistance = " + String.format("%.6f", R) + " Ω");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 4) { // Series R
            JLabel r1L = new JLabel("R1 (Ω):");
            JTextField r1Field = new JTextField(15);
            JLabel r2L = new JLabel("R2 (Ω):");
            JTextField r2Field = new JTextField(15);
            JLabel r3L = new JLabel("R3 (Ω) [optional]:");
            JTextField r3Field = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(r1L, gbc);
            gbc.gridx = 1; panel.add(r1Field, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(r2L, gbc);
            gbc.gridx = 1; panel.add(r2Field, gbc);
            gbc.gridx = 0; gbc.gridy = 2; panel.add(r3L, gbc);
            gbc.gridx = 1; panel.add(r3Field, gbc);

            JButton calc = createStyledButton("Calculate Series Resistance");
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double r1 = Double.parseDouble(r1Field.getText());
                    double r2 = Double.parseDouble(r2Field.getText());
                    double total = r1 + r2;
                    String r3Text = r3Field.getText().trim();
                    if (!r3Text.isEmpty()) {
                        double r3 = Double.parseDouble(r3Text);
                        total += r3;
                    }
                    result.setText("Total Series Resistance = " + String.format("%.2f", total) + " Ω");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 5) { // Parallel
            JLabel r1L = new JLabel("R1 (Ω):");
            JTextField r1Field = new JTextField(15);
            JLabel r2L = new JLabel("R2 (Ω):");
            JTextField r2Field = new JTextField(15);
            JLabel r3L = new JLabel("R3 (Ω) [optional]:");
            JTextField r3Field = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(r1L, gbc);
            gbc.gridx = 1; panel.add(r1Field, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(r2L, gbc);
            gbc.gridx = 1; panel.add(r2Field, gbc);
            gbc.gridx = 0; gbc.gridy = 2; panel.add(r3L, gbc);
            gbc.gridx = 1; panel.add(r3Field, gbc);

            JButton calc = createStyledButton("Calculate Parallel Resistance");
            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double r1 = Double.parseDouble(r1Field.getText());
                    double r2 = Double.parseDouble(r2Field.getText());
                    double invTotal = 1.0 / r1 + 1.0 / r2;
                    String r3Text = r3Field.getText().trim();
                    if (!r3Text.isEmpty()) {
                        double r3 = Double.parseDouble(r3Text);
                        invTotal += 1.0 / r3;
                    }
                    double total = 1.0 / invTotal;
                    result.setText("Total Parallel Resistance = " + String.format("%.2f", total) + " Ω");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setPreferredSize(new Dimension(350, 40));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}

// ========== MACHINES CALCULATOR ==========
class MachinesCalculator extends JFrame {
    public MachinesCalculator() {
        setTitle("Machines Calculator");
        setSize(600, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Machines", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        contentPanel.setBackground(new Color(240, 248, 255));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));

        String[] formulas = {
            "Mechanical Advantage (MA = L/E)",
            "Velocity Ratio (VR = de/dl)",
            "Efficiency (η = MA/VR × 100)",
            "Work Input (W = E × de)",
            "Work Output (W = L × dl)"
        };

        for (int i = 0; i < formulas.length; i++) {
            final int type = i + 1;
            JButton btn = createStyledButton(formulas[i]);
            btn.addActionListener(e -> showDialog(type));
            contentPanel.add(btn);
        }

        panel.add(contentPanel, BorderLayout.CENTER);
        add(panel);
        setVisible(true);
    }

    private void showDialog(int type) {
        JDialog dialog = new JDialog(this, "Calculator", true);
        dialog.setSize(520, 380);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel result = new JLabel("");
        result.setFont(new Font("Arial", Font.BOLD, 16));
        result.setForeground(new Color(0, 100, 0));

        if (type == 1) { // MA = L / E
            JLabel lL = new JLabel("Load (N):");
            JTextField lField = new JTextField(15);
            JLabel eL = new JLabel("Effort (N):");
            JTextField eField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(lL, gbc);
            gbc.gridx = 1; panel.add(lField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(eL, gbc);
            gbc.gridx = 1; panel.add(eField, gbc);

            JButton calc = createStyledButton("Calculate MA");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double L = Double.parseDouble(lField.getText());
                    double E = Double.parseDouble(eField.getText());
                    double ma = L / E;
                    result.setText("Mechanical Advantage = " + String.format("%.2f", ma));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 2) { // VR = de / dl
            JLabel deL = new JLabel("Effort distance de (m):");
            JTextField deField = new JTextField(15);
            JLabel dlL = new JLabel("Load distance dl (m):");
            JTextField dlField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(deL, gbc);
            gbc.gridx = 1; panel.add(deField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(dlL, gbc);
            gbc.gridx = 1; panel.add(dlField, gbc);

            JButton calc = createStyledButton("Calculate VR");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double de = Double.parseDouble(deField.getText());
                    double dl = Double.parseDouble(dlField.getText());
                    double vr = de / dl;
                    result.setText("Velocity Ratio = " + String.format("%.2f", vr));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 3) { // η = MA / VR * 100
            JLabel maL = new JLabel("Mechanical Advantage (MA):");
            JTextField maField = new JTextField(15);
            JLabel vrL = new JLabel("Velocity Ratio (VR):");
            JTextField vrField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(maL, gbc);
            gbc.gridx = 1; panel.add(maField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(vrL, gbc);
            gbc.gridx = 1; panel.add(vrField, gbc);

            JButton calc = createStyledButton("Calculate Efficiency");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double maVal = Double.parseDouble(maField.getText());
                    double vrVal = Double.parseDouble(vrField.getText());
                    double eff = (maVal / vrVal) * 100;
                    result.setText("Efficiency = " + String.format("%.2f", eff) + " %");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 4) { // Work input W = E * de
            JLabel eL = new JLabel("Effort (N):");
            JTextField eField = new JTextField(15);
            JLabel deL = new JLabel("Effort distance de (m):");
            JTextField deField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(eL, gbc);
            gbc.gridx = 1; panel.add(eField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(deL, gbc);
            gbc.gridx = 1; panel.add(deField, gbc);

            JButton calc = createStyledButton("Calculate Work Input");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double E = Double.parseDouble(eField.getText());
                    double de = Double.parseDouble(deField.getText());
                    double W = E * de;
                    result.setText("Work Input = " + String.format("%.2f", W) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

        } else if (type == 5) { // Work output W = L * dl
            JLabel lL = new JLabel("Load (N):");
            JTextField lField = new JTextField(15);
            JLabel dlL = new JLabel("Load distance dl (m):");
            JTextField dlField = new JTextField(15);

            gbc.gridx = 0; gbc.gridy = 0; panel.add(lL, gbc);
            gbc.gridx = 1; panel.add(lField, gbc);
            gbc.gridx = 0; gbc.gridy = 1; panel.add(dlL, gbc);
            gbc.gridx = 1; panel.add(dlField, gbc);

            JButton calc = createStyledButton("Calculate Work Output");
            gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
            panel.add(calc, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            panel.add(result, gbc);

            calc.addActionListener(e -> {
                try {
                    double L = Double.parseDouble(lField.getText());
                    double dl = Double.parseDouble(dlField.getText());
                    double W = L * dl;
                    result.setText("Work Output = " + String.format("%.2f", W) + " J");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.setPreferredSize(new Dimension(350, 40));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(70, 130, 180));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}


