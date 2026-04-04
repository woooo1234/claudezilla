package com.league.claudebot;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URI;

public class PropertyDetailFrame extends JFrame {

    public PropertyDetailFrame(Property p) {
        setTitle(p.getFullAddress());
        setSize(480, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(0, 0));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 50, 80));
        header.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel address = new JLabel("<html><b>" + p.getStreet() + "</b><br>"
                + p.getCity() + ", " + p.getState() + " " + p.getZipcode() + "</html>");
        address.setForeground(Color.WHITE);
        address.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel statusBadge = new JLabel(formatStatus(p.getStatus()));
        statusBadge.setForeground(Color.WHITE);
        statusBadge.setFont(new Font("SansSerif", Font.BOLD, 12));
        statusBadge.setOpaque(true);
        statusBadge.setBackground(statusColor(p.getStatus()));
        statusBadge.setBorder(new EmptyBorder(3, 8, 3, 8));

        header.add(address, BorderLayout.CENTER);
        header.add(statusBadge, BorderLayout.EAST);

        // Price row
        JPanel priceRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 12));
        priceRow.setBackground(new Color(245, 248, 255));
        priceRow.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        JLabel price = new JLabel(p.getFormattedPrice());
        price.setFont(new Font("SansSerif", Font.BOLD, 26));
        price.setForeground(new Color(30, 50, 80));
        priceRow.add(price);

        if (p.getPriceChange() != 0) {
            JLabel change = new JLabel(p.getFormattedPriceChange());
            change.setFont(new Font("SansSerif", Font.PLAIN, 13));
            change.setForeground(p.getPriceChange() < 0 ? new Color(0, 150, 60) : new Color(200, 30, 30));
            priceRow.add(change);
        }

        // Details grid
        JPanel details = new JPanel(new GridLayout(0, 2, 0, 0));
        details.setBorder(new EmptyBorder(8, 20, 8, 20));
        details.setBackground(Color.WHITE);

        addRow(details, "Type",         formatHomeType(p.getHomeType()));
        addRow(details, "Bedrooms",     p.getBeds() > 0 ? p.getBeds() + " beds" : "—");
        addRow(details, "Bathrooms",    p.getBaths() > 0 ? String.format("%.1f baths", p.getBaths()) : "—");
        addRow(details, "Square Feet",  p.getArea() > 0 ? String.format("%,.0f sq ft", p.getArea()) : "—");
        addRow(details, "Days Listed",  p.getDaysOnZillow() + " days");

        // Footer button
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 14));
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        JButton openBtn = new JButton("Open Listing in Browser");
        openBtn.setOpaque(true);
        openBtn.setContentAreaFilled(true);
        openBtn.setBorderPainted(false);
        openBtn.setBackground(new Color(0, 120, 200));
        openBtn.setForeground(Color.WHITE);
        openBtn.setFocusPainted(false);
        openBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        openBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        openBtn.addActionListener(e -> openUrl(p.getUrl()));
        footer.add(openBtn);

        root.add(header, BorderLayout.NORTH);
        root.add(priceRow, BorderLayout.CENTER);

        JPanel mid = new JPanel(new BorderLayout());
        mid.add(priceRow, BorderLayout.NORTH);
        mid.add(details, BorderLayout.CENTER);
        mid.add(footer, BorderLayout.SOUTH);

        root.add(header, BorderLayout.NORTH);
        root.add(mid, BorderLayout.CENTER);

        setContentPane(root);
    }

    private void addRow(JPanel panel, String label, String value) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(Color.GRAY);
        lbl.setBorder(new EmptyBorder(10, 0, 10, 10));

        JLabel val = new JLabel(value);
        val.setFont(new Font("SansSerif", Font.PLAIN, 13));
        val.setBorder(new EmptyBorder(10, 0, 10, 0));

        panel.add(lbl);
        panel.add(val);
    }

    private String formatHomeType(String type) {
        if (type == null) return "—";
        String lower = type.replace("_", " ").toLowerCase();
        return lower.substring(0, 1).toUpperCase() + lower.substring(1);
    }

    private String formatStatus(String status) {
        if (status == null) return "";
        return switch (status) {
            case "FOR_SALE" -> "For Sale";
            case "FOR_RENT" -> "For Rent";
            case "SOLD"     -> "Sold";
            default         -> status;
        };
    }

    private Color statusColor(String status) {
        if (status == null) return Color.GRAY;
        return switch (status) {
            case "FOR_SALE" -> new Color(0, 140, 60);
            case "FOR_RENT" -> new Color(0, 100, 200);
            case "SOLD"     -> new Color(180, 60, 0);
            default         -> Color.DARK_GRAY;
        };
    }

    private void openUrl(String url) {
        if (url == null || url.isEmpty()) return;
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not open browser:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
