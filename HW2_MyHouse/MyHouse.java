
import java.awt.*;
import javax.swing.*;

public class MyHouse extends JFrame {

    public MyHouse() {

        setTitle("我的小房子");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // 建立繪圖面板
        MyHousePanel panel = new MyHousePanel();

        // 設定繪圖區域為 500 × 400
        panel.setPreferredSize(new Dimension(500, 400));

        add(panel);

        // 自動調整視窗大小
        pack();

        // 視窗置中
        setLocationRelativeTo(null);

        setVisible(true);
    }


    public static void main(String[] args) {

        new MyHouse();

    }
}


// ========================================
// 繪圖面板
// ========================================

class MyHousePanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);


        // =========================
        // 1. 天空與草地
        // =========================

        // 天空
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 500, 200);

        // 草地
        g.setColor(new Color(100, 180, 90));
        g.fillRect(0, 200, 500, 200);


        // =========================
        // 2. 太陽與光芒
        // =========================

        int sunX = 400;
        int sunY = 75;
        int radius = 45;

        // 畫出 12 條太陽光芒
        g.setColor(Color.ORANGE);

        for (int i = 0; i < 12; i++) {

            double angle = Math.toRadians(i * 30);

            int x1 = sunX + (int)(Math.cos(angle) * radius);
            int y1 = sunY + (int)(Math.sin(angle) * radius);

            int x2 = sunX + (int)(Math.cos(angle) * (radius + 20));
            int y2 = sunY + (int)(Math.sin(angle) * (radius + 20));

            g.drawLine(x1, y1, x2, y2);
        }

        // 太陽本體
        g.setColor(Color.YELLOW);
        g.fillOval(370, 45, 60, 60);


        // =========================
        // 3. 雲朵
        // =========================

        g.setColor(Color.WHITE);

        // 第一朵雲：三個重疊的白色圓形
        g.fillOval(45, 65, 55, 40);
        g.fillOval(75, 45, 60, 55);
        g.fillOval(110, 65, 55, 40);

        // 第二朵雲：三個重疊的白色圓形
        g.fillOval(225, 85, 45, 35);
        g.fillOval(250, 65, 55, 50);
        g.fillOval(280, 85, 45, 35);


        // =========================
        // 4. 房屋主體
        // =========================

        // 房屋牆壁
        g.setColor(new Color(255, 218, 170));
        g.fillRect(130, 190, 240, 170);

        // 房屋外框
        g.setColor(new Color(120, 70, 40));
        g.drawRect(130, 190, 240, 170);


        // =========================
        // 5. 屋頂
        // 使用三條 drawLine 畫三角形
        // =========================

        g.setColor(new Color(150, 55, 45));

        // 左側斜線
        g.drawLine(110, 195, 250, 90);

        // 右側斜線
        g.drawLine(250, 90, 390, 195);

        // 屋頂底線
        g.drawLine(110, 195, 390, 195);


        // =========================
        // 6. 門
        // =========================

        // 門的主體
        g.setColor(new Color(130, 75, 40));
        g.fillRoundRect(220, 265, 65, 95, 10, 10);

        // 門把
        g.setColor(Color.YELLOW);
        g.fillOval(270, 310, 9, 9);


        // =========================
        // 7. 窗戶
        // 至少兩扇
        // =========================

        // 左邊窗戶
        g.setColor(new Color(180, 225, 245));
        g.fillRect(155, 225, 45, 45);

        g.setColor(Color.WHITE);
        g.drawRect(155, 225, 45, 45);

        // 窗戶十字框
        g.drawLine(177, 225, 177, 270);
        g.drawLine(155, 247, 200, 247);


        // 右邊窗戶
        g.setColor(new Color(180, 225, 245));
        g.fillRect(300, 225, 45, 45);

        g.setColor(Color.WHITE);
        g.drawRect(300, 225, 45, 45);

        // 窗戶十字框
        g.drawLine(322, 225, 322, 270);
        g.drawLine(300, 247, 345, 247);


        // =========================
        // 8. 學號與姓名
        // =========================

        g.setColor(Color.BLACK);
        g.setFont(new Font("微軟正黑體", Font.PLAIN, 14));

        g.drawString("學號：請填入學號", 15, 385);
        g.drawString("姓名：請填入姓名", 330, 385);

    }
}
