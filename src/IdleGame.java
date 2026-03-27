// ═══════════════════════════════════════════════════════════════
//   🏆 Idle Game - 🍉 ETangMo Edition
//   รวมทุก OOP หลักการ: Encapsulation, Association, Inheritance,
//   Polymorphism, Overloading, Overriding, Abstract Class, Interface
// ═══════════════════════════════════════════════════════════════
// chcp 65001; javac IdleGame.java; java IdleGame

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// ─────────────────────────────────────────────
// 1. INTERFACE CLASS
// ─────────────────────────────────────────────
interface Saveable {
    String getSaveData();

    void loadSaveData(String data);

    void reset();
}

// ─────────────────────────────────────────────
// 2. ABSTRACT CLASS + Encapsulation + Overloading + Overriding
// ─────────────────────────────────────────────
abstract class Building implements Saveable {

    // ENCAPSULATION: private fields
    private String name;
    private String emoji;
    private int level;
    private double baseCost;
    private double initialBaseCost;
    private double baseProduction;
    private int count;

    // OVERLOADING (1): constructor with 4 params
    public Building(String name, String emoji, double baseCost, double baseProduction) {
        this.name = name;
        this.emoji = emoji;
        this.level = 1;
        this.baseCost = baseCost;
        this.initialBaseCost = baseCost;
        this.baseProduction = baseProduction;
        this.count = 0;
    }

    // OVERLOADING (2): constructor with 5 params
    public Building(String name, String emoji, double baseCost, double baseProduction, int count) {
        this(name, emoji, baseCost, baseProduction);
        this.count = count;
    }

    // Abstract methods (subclass must implement)
    public abstract String getDescription();

    public abstract double getBonusMultiplier();

    // OVERRIDING: toString
    @Override
    public String toString() {
        return String.format("[%s] %s (Lv.%d) x%d",
                emoji, name, level, count);
    }

    // ENCAPSULATION: Getters
    public String getName() {
        return name;
    }

    public String getEmoji() {
        return emoji;
    }

    public int getLevel() {
        return level;
    }

    public int getCount() {
        return count;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public double getBaseProduction() {
        return baseProduction;
    }

    // ENCAPSULATION: Setters
    public void setLevel(int level) {
        this.level = level;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public double getCurrentCost() {
        return baseCost * Math.pow(1.15, count) * level;
    }

    public double getTotalProduction() {
        return baseProduction * count * level * getBonusMultiplier();
    }

    public void purchase() {
        count++;
    }

    public void purchase(int amount) {
        count += amount;
    } // OVERLOADING (3)

    public void upgrade() {
        level++;
        baseCost *= 2;
    }

    // Interface: Saveable
    @Override
    public String getSaveData() {
        return name + "," + level + "," + count;
    }

    @Override
    public void loadSaveData(String data) {
        String[] p = data.split(",");
        if (p.length >= 3) {
            this.level = Integer.parseInt(p[1]);
            this.count = Integer.parseInt(p[2]);
            this.baseCost = this.initialBaseCost * Math.pow(2, this.level - 1);
        }
    }

    @Override
    public void reset() {
        this.level = 1;
        this.count = 0;
        this.baseCost = this.initialBaseCost;
    }
}

// ─────────────────────────────────────────────
// 3. INHERITANCE + OVERRIDING (concrete classes)
// ─────────────────────────────────────────────
class FarmBuilding extends Building {
    private double soilFertility;

    public FarmBuilding() {
        super("Farm", "🌽", 10, 0.1);
        this.soilFertility = 1.0;
    }

    @Override // OVERRIDING
    public String getDescription() {
        return "Produces food. Fertility bonus: x" + soilFertility;
    }

    @Override // OVERRIDING
    public double getBonusMultiplier() {
        return soilFertility;
    }

    // OVERLOADING (4): upgrade with extra parameter
    public void upgrade(double fertilityBoost) {
        super.upgrade();
        this.soilFertility += fertilityBoost;
    }
}

class MineBuilding extends Building {
    private double oreRichness;

    public MineBuilding() {
        super("Mine", "⛏️", 100, 0.5);
        this.oreRichness = 1.2;
    }

    @Override
    public String getDescription() {
        return "Extracts ore. Richness: x" + oreRichness;
    }

    @Override
    public double getBonusMultiplier() {
        return oreRichness;
    }
}

class FactoryBuilding extends Building {
    private double efficiency;
    private int workerCount;

    public FactoryBuilding() {
        super("Factory", "🏭", 1000, 5.0);
        this.efficiency = 1.5;
        this.workerCount = 10;
    }

    @Override
    public String getDescription() {
        return String.format("Industrial factory. Efficiency: %.1f | Workers: %d",
                efficiency, workerCount);
    }

    @Override
    public double getBonusMultiplier() {
        return efficiency * (1 + workerCount * 0.01);
    }

    @Override // OVERRIDING toString (adds worker info)
    public String toString() {
        return super.toString() + " [Workers:" + workerCount + "]";
    }

    public void hireWorkers(int n) {
        workerCount += n;
    }

    public int getWorkerCount() {
        return workerCount;
    }
}

class SpaceStationBuilding extends Building {
    private double techMultiplier;
    private String stationName;

    public SpaceStationBuilding() {
        super("Space Station", "🚀", 100000, 500.0);
        this.techMultiplier = 3.0;
        this.stationName = "ISS-Alpha";
    }

    // OVERLOADING (5): constructor with station name
    public SpaceStationBuilding(String stationName) {
        super("Space Station", "🚀", 100000, 500.0);
        this.techMultiplier = 3.0;
        this.stationName = stationName;
    }

    @Override
    public String getDescription() {
        return String.format("Space station '%s'. Tech: x%.1f", stationName, techMultiplier);
    }

    @Override
    public double getBonusMultiplier() {
        return techMultiplier;
    }

    @Override
    public String toString() {
        return "⭐ " + super.toString() + " [" + stationName + "]";
    }
}

// ─────────────────────────────────────────────
// 4. PLAYER CLASS (Encapsulation + Association)
// ─────────────────────────────────────────────
class Player implements Saveable {

    // ENCAPSULATION: all private
    private String playerName;
    private double gold;
    private double totalEarned;
    private int prestigeLevel;
    private double prestigeBonus;
    private long lastTickTime;

    // ASSOCIATION: Player "has" a list of Building
    private List<Building> buildings;

    public Player(String playerName) {
        this.playerName = playerName;
        this.gold = 0;
        this.totalEarned = 0;
        this.prestigeLevel = 0;
        this.prestigeBonus = 1.0;
        this.lastTickTime = System.currentTimeMillis();

        // ASSOCIATION
        this.buildings = new ArrayList<>();
        buildings.add(new FarmBuilding());
        buildings.add(new MineBuilding());
        buildings.add(new FactoryBuilding());
        buildings.add(new SpaceStationBuilding());
    }

    // OVERLOADING (6): addGold with double
    public void addGold(double amount) {
        double earned = amount * prestigeBonus;
        gold += earned;
        totalEarned += earned;
    }

    // OVERLOADING (7): addGold with int
    public void addGold(int amount) {
        addGold((double) amount);
    }

    public double tick() {
        long now = System.currentTimeMillis();
        double delta = (now - lastTickTime) / 1000.0;
        lastTickTime = now;
        double prod = getTotalProductionPerSecond() * delta;
        addGold(prod);
        return prod;
    }

    public double getTotalProductionPerSecond() {
        double total = 0;
        // POLYMORPHISM: Building reference calls overridden methods
        for (Building b : buildings) {
            total += b.getTotalProduction(); // polymorphic dispatch
        }
        return total;
    }

    public boolean purchaseBuilding(int index) {
        Building b = getBuildingAt(index);
        if (b == null)
            return false;
        double cost = b.getCurrentCost();
        if (gold >= cost) {
            gold -= cost;
            b.purchase();
            return true;
        }
        return false;
    }

    public boolean upgradeBuilding(int index) {
        Building b = getBuildingAt(index);
        if (b == null)
            return false;
        double cost = b.getCurrentCost() * 10;
        if (gold >= cost) {
            gold -= cost;
            b.upgrade();
            return true;
        }
        return false;
    }

    public void clickCollect() {
        double clickValue = 1 + getTotalProductionPerSecond() * 0.01;
        addGold(clickValue);
    }

    public boolean prestige() {
        if (totalEarned >= 1_000_000) {
            prestigeLevel++;
            prestigeBonus = 1.0 + prestigeLevel * 0.25;
            gold = 0;
            totalEarned = 0;
            for (Building b : buildings)
                b.reset();
            return true;
        }
        return false;
    }

    // Getters
    public String getPlayerName() {
        return playerName;
    }

    public double getGold() {
        return gold;
    }

    public double getTotalEarned() {
        return totalEarned;
    }

    public int getPrestigeLevel() {
        return prestigeLevel;
    }

    public double getPrestigeBonus() {
        return prestigeBonus;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public Building getBuildingAt(int i) {
        return (i >= 0 && i < buildings.size()) ? buildings.get(i) : null;
    }

    @Override
    public String getSaveData() {
        StringBuilder sb = new StringBuilder();
        sb.append(playerName).append("|").append(gold).append("|")
                .append(totalEarned).append("|").append(prestigeLevel);
        for (Building b : buildings)
            sb.append("|").append(b.getSaveData());
        return sb.toString();
    }

    @Override
    public void loadSaveData(String data) {
        try {
            String[] parts = data.split("\\|");
            playerName = parts[0];
            gold = Double.parseDouble(parts[1]);
            totalEarned = Double.parseDouble(parts[2]);
            prestigeLevel = Integer.parseInt(parts[3]);
            prestigeBonus = 1.0 + prestigeLevel * 0.25;
            for (int i = 0; i < buildings.size() && (i + 4) < parts.length; i++) {
                buildings.get(i).loadSaveData(parts[i + 4]);
            }
        } catch (Exception e) {
            System.out.println("⚠️  Load failed: " + e.getMessage());
            throw new RuntimeException("Invalid Save Code");
        }
    }

    @Override
    public void reset() {
        gold = 0;
        totalEarned = 0;
        prestigeLevel = 0;
        prestigeBonus = 1.0;
        buildings.forEach(Building::reset);
    }

    @Override
    public String toString() {
        return String.format("Player: %s | Gold: %.2f | Prestige: Lv%d (x%.2f)",
                playerName, gold, prestigeLevel, prestigeBonus);
    }
}

// ─────────────────────────────────────────────
// 5. MAIN GAME CLASS (Swing UI Edition)
// ─────────────────────────────────────────────
public class IdleGame extends JFrame {

    private Player player;

    // UI Components
    private JLabel lblName, lblGold, lblProd, lblPrestige, lblTotal;
    private JPanel buildingsPanel;
    private Timer gameTimer;

    // UI references to update dynamically
    private List<JLabel> buildingInfoLabels = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set native look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }
            new IdleGame().start();
        });
    }

    public IdleGame() {
        super("🏆 Idle Game - 🍉 ETangMo Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 30)); // Dark theme
    }

    public void start() {
        String name = JOptionPane.showInputDialog(this, "Enter your name:", "");
        if (name == null || name.trim().isEmpty())
            name = "";
        player = new Player(name.trim());

        initUI();

        // 5 ticks per second for smoother update
        gameTimer = new Timer(200, e -> {
            player.tick();
            updateUIState();
        });
        gameTimer.start();

        setVisible(true);
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));

        // --- HEADER ---
        JPanel headerPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        headerPanel.setBackground(new Color(45, 45, 48));

        Font headerFont = new Font("Segoe UI Emoji", Font.BOLD, 18);
        Color textColor = Color.WHITE;

        lblName = createLabel("👤 " + player.getPlayerName(), headerFont, textColor);
        lblGold = createLabel("💰 Gold: 0", headerFont, new Color(255, 215, 0));
        lblProd = createLabel("📈 Prod: 0.00/s", headerFont, new Color(144, 238, 144));

        lblTotal = createLabel("🏆 Total Earned: 0", headerFont, textColor);
        lblPrestige = createLabel("⭐ Prestige Lv.0 (x1.0)", headerFont, new Color(200, 150, 255));

        headerPanel.add(lblName);
        headerPanel.add(lblGold);
        headerPanel.add(lblProd);
        headerPanel.add(new JLabel("")); // Spacer
        headerPanel.add(lblTotal);
        headerPanel.add(lblPrestige);

        add(headerPanel, BorderLayout.NORTH);

        // --- CENTER (Buildings) ---
        buildingsPanel = new JPanel();
        buildingsPanel.setLayout(new BoxLayout(buildingsPanel, BoxLayout.Y_AXIS));
        buildingsPanel.setBackground(new Color(30, 30, 30));

        JScrollPane scrollPane = new JScrollPane(buildingsPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        rebuildBuildingsUI();

        // --- FOOTER (Actions) ---
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        footerPanel.setBackground(new Color(45, 45, 48));

        JButton btnClick = createButton("👆 Click (+Gold)", new Color(70, 130, 180));
        btnClick.setPreferredSize(new Dimension(180, 45));
        btnClick.setFont(new Font("Segoe UI Emoji", Font.BOLD, 15));
        btnClick.addActionListener(e -> {
            player.clickCollect();
            updateUIState();
        });

        JButton btnPrestige = createButton("🌟 Prestige", new Color(138, 43, 226));
        btnPrestige.setPreferredSize(new Dimension(150, 45));
        btnPrestige.addActionListener(e -> {
            if (player.prestige()) {
                JOptionPane.showMessageDialog(this, "🌟 PRESTIGE! You gained a permanent bonus!");
                rebuildBuildingsUI(); // Reset UI state for counts
            } else {
                JOptionPane.showMessageDialog(this,
                        "❌ Need 1,000,000 total earned to Prestige.\nYou have: " + fmt(player.getTotalEarned()),
                        "Cannot Prestige", JOptionPane.WARNING_MESSAGE);
            }
            updateUIState();
        });

        JButton btnSave = createButton("💾 Save", new Color(60, 179, 113));
        btnSave.setPreferredSize(new Dimension(120, 45));
        btnSave.addActionListener(e -> {
            JTextArea area = new JTextArea(player.getSaveData());
            area.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Save Code (Copy this)",
                    JOptionPane.INFORMATION_MESSAGE);
            gameTimer.start(); // Ensure timer continues if paused
        });

        JButton btnLoad = createButton("📂 Load", new Color(205, 92, 92));
        btnLoad.setPreferredSize(new Dimension(120, 45));
        btnLoad.addActionListener(e -> {
            String data = JOptionPane.showInputDialog(this, "Paste save code:");
            if (data != null && !data.trim().isEmpty()) {
                try {
                    player.loadSaveData(data.trim());
                    rebuildBuildingsUI();
                    updateUIState();
                    JOptionPane.showMessageDialog(this, "Game Loaded!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Save Code!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        footerPanel.add(btnClick);
        footerPanel.add(btnPrestige);
        footerPanel.add(btnSave);
        footerPanel.add(btnLoad);

        add(footerPanel, BorderLayout.SOUTH);
    }

    private void rebuildBuildingsUI() {
        buildingsPanel.removeAll();
        buildingInfoLabels.clear();

        List<Building> buildings = player.getBuildings();
        for (int i = 0; i < buildings.size(); i++) {
            Building b = buildings.get(i);
            int idx = i; // for lambdas

            JPanel bPanel = new JPanel(new BorderLayout(10, 5));
            bPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createEmptyBorder(5, 15, 5, 15),
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(new Color(80, 80, 80), 1, true),
                            BorderFactory.createEmptyBorder(10, 10, 10, 10))));
            bPanel.setBackground(new Color(40, 40, 40));
            bPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100)); // Limit height

            // Info text (emoji, name, level, count)
            JLabel lblInfo = createLabel(b.toString(), new Font("Segoe UI Emoji", Font.BOLD, 16), Color.WHITE);
            buildingInfoLabels.add(lblInfo);

            JLabel lblDesc = createLabel(" 💬 " + b.getDescription(), new Font("Segoe UI Emoji", Font.ITALIC, 13),
                    Color.LIGHT_GRAY);

            JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
            textPanel.setOpaque(false);
            textPanel.add(lblInfo);
            textPanel.add(lblDesc);

            // Buttons
            JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            btnPanel.setOpaque(false);

            JButton btnBuy = createButton("Buy (" + fmt(b.getCurrentCost()) + ")", new Color(46, 139, 87));
            btnBuy.setPreferredSize(new Dimension(140, 35));
            btnBuy.addActionListener(e -> {
                if (player.purchaseBuilding(idx)) {
                    updateUIState();
                }
            });

            JButton btnUpgrade = createButton("Upg (" + fmt(b.getCurrentCost() * 10) + ")", new Color(210, 105, 30));
            btnUpgrade.setPreferredSize(new Dimension(140, 35));
            btnUpgrade.addActionListener(e -> {
                if (player.upgradeBuilding(idx)) {
                    updateUIState();
                }
            });

            // Update button texts dynamically based on current cost
            btnBuy.putClientProperty("btnType", "buy");
            btnBuy.putClientProperty("bIdx", idx);
            btnUpgrade.putClientProperty("btnType", "upg");
            btnUpgrade.putClientProperty("bIdx", idx);

            btnPanel.add(btnBuy);
            btnPanel.add(btnUpgrade);

            bPanel.add(textPanel, BorderLayout.CENTER);
            bPanel.add(btnPanel, BorderLayout.EAST);

            buildingsPanel.add(bPanel);
        }

        buildingsPanel.revalidate();
        buildingsPanel.repaint();
    }

    private void updateUIState() {
        lblGold.setText("💰 Gold: " + fmt(player.getGold()));
        lblProd.setText("📈 Prod: " + fmt(player.getTotalProductionPerSecond() * player.getPrestigeBonus()) + "/s");
        lblTotal.setText("🏆 Total: " + fmt(player.getTotalEarned()));
        lblPrestige.setText(
                String.format("⭐ Prestige Lv.%d (x%.2f)", player.getPrestigeLevel(), player.getPrestigeBonus()));

        List<Building> buildings = player.getBuildings();
        for (int i = 0; i < buildings.size() && i < buildingInfoLabels.size(); i++) {
            Building b = buildings.get(i);
            buildingInfoLabels.get(i).setText(b.toString());
        }

        // Update button texts (costs)
        for (Component c : buildingsPanel.getComponents()) {
            if (c instanceof JPanel) {
                JPanel bp = (JPanel) c;
                for (Component comp : bp.getComponents()) { // Center, East
                    if (comp instanceof JPanel) {
                        for (Component btnc : ((JPanel) comp).getComponents()) {
                            if (btnc instanceof JButton) {
                                JButton btn = (JButton) btnc;
                                String type = (String) btn.getClientProperty("btnType");
                                Integer bIdx = (Integer) btn.getClientProperty("bIdx");
                                if (type != null && bIdx != null && bIdx < buildings.size()) {
                                    Building b = buildings.get(bIdx);
                                    if (type.equals("buy")) {
                                        btn.setText("Buy (" + fmt(b.getCurrentCost()) + ")");
                                        btn.setEnabled(player.getGold() >= b.getCurrentCost());
                                    } else if (type.equals("upg")) {
                                        btn.setText("Upg (" + fmt(b.getCurrentCost() * 10) + ")");
                                        btn.setEnabled(player.getGold() >= b.getCurrentCost() * 10);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private JLabel createLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        return lbl;
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        // Fix Windows LookAndFeel overriding button background color
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(bg.darker(), 1, true),
                new EmptyBorder(5, 10, 5, 10)));
        return btn;
    }

    private String fmt(double n) {
        if (n >= 1e9)
            return String.format("%.2fB", n / 1e9);
        if (n >= 1e6)
            return String.format("%.2fM", n / 1e6);
        if (n >= 1e3)
            return String.format("%.2fK", n / 1e3);
        return String.format("%.2f", n);
    }
}
