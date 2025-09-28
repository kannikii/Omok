import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class OmokMini extends JFrame {
    
    final int LINE_NUM = 19; // 바둑판의 줄 수
    final int LINE_WIDTH = 30; // 바둑판의 줄 간격
    final int BOARD_SIZE = LINE_WIDTH * (LINE_NUM - 1); // 바둑돌을 놓는 크기
    final int STONE_SIZE = (int)(LINE_WIDTH * 0.8); // 돌의 크기
    
    final int X0; // 바둑판 격자의 시작위치 x좌표
    final int Y0; // 바둑판 격자의 시작위치 y좌표
    
    final int FRAME_WIDTH; // Frame의 폭
    final int FRAME_HEIGHT; // Frame의 높이
    
    Image img = null;
    Graphics gImg = null;
    
    boolean myTime = false; // 검은돌, 흰돌의 순서를 나타내는 변수
    
    // 오목 판별을 위해서 필요한 변수들
    private int[][] map = new int[LINE_NUM][LINE_NUM]; // 오목판에 놓은 돌의 색을 저장할 배열 변수
    public static final int BLACK = 1, WHITE = -1; // 흑과 백을 나타내는 상수
    private int color = BLACK; // 게임을 시작할 때 돌의 색깔
    
    public OmokMini(String title) {
        super(title);

        // Event Handler를 등록한다.
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleMousePressed(e);
            }
        });
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        
        setBackground(new Color(206, 167, 61));
        setVisible(true);
        Insets insets = getInsets();
        
        X0 = insets.left + LINE_WIDTH;
        Y0 = insets.top + LINE_WIDTH;
        
        FRAME_WIDTH = BOARD_SIZE + LINE_WIDTH * 2 + insets.left + insets.right;
        FRAME_HEIGHT = BOARD_SIZE + LINE_WIDTH * 2 + insets.top + insets.bottom;
        
        setBounds(100, 100, FRAME_WIDTH, FRAME_HEIGHT);
        img = createImage(FRAME_WIDTH, FRAME_HEIGHT);
        gImg = img.getGraphics();
        gImg.setColor(Color.BLACK);
        setResizable(false);
        drawBoard(gImg);
    }
    
    public void paint(Graphics g) {
        if (img == null) return;
        g.drawImage(img, 0, 0, this);
    }
    
    public void drawBoard(Graphics g) {
        for (int i = 0; i < LINE_NUM; i++) {
            g.drawLine(X0, Y0 + i * LINE_WIDTH, X0 + BOARD_SIZE, Y0 + i * LINE_WIDTH);
            g.drawLine(X0 + i * LINE_WIDTH, Y0, X0 + i * LINE_WIDTH, Y0 + BOARD_SIZE);
        }
    }
    
    private void handleMousePressed(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        System.out.println("[" + x + "][" + y + "]");
        
        if (x < X0 - LINE_WIDTH / 2 || x > X0 + (LINE_NUM - 1) * LINE_WIDTH + LINE_WIDTH / 2) return;
        if (y < Y0 - LINE_WIDTH / 2 || y > Y0 + (LINE_NUM - 1) * LINE_WIDTH + LINE_WIDTH / 2) return;
        
        x = (x - X0 + LINE_WIDTH / 2) / LINE_WIDTH * LINE_WIDTH + X0;
        y = (y - Y0 + LINE_WIDTH / 2) / LINE_WIDTH * LINE_WIDTH + Y0;
        
        int mx = (x - X0) / LINE_WIDTH;
        int my = (y - Y0) / LINE_WIDTH;
        
        if (map[mx][my] == BLACK || map[mx][my] == WHITE) {
            JOptionPane.showMessageDialog(null, "돌 위에 놓을 수 없습니다.");
            return;
        }
        
        x -= STONE_SIZE / 2;
        y -= STONE_SIZE / 2;
        
        if (e.getModifiersEx() == MouseEvent.BUTTON1_DOWN_MASK) {
            color = BLACK;
            if (!myTime) {
                gImg.setColor(Color.BLACK);
                gImg.fillOval(x, y, STONE_SIZE, STONE_SIZE);
                
                map[mx][my] = color;
                if (judgment(new Point(mx, my), color)) {
                    JOptionPane.showMessageDialog(null, "검은 돌이 이겼습니다.");
                }
                myTime = true;
            } else {
                System.out.println("흰 돌을 놓을 차례입니다.");
            }
        } else if (e.getModifiersEx() == MouseEvent.BUTTON3_DOWN_MASK) {
            color = WHITE;
            if (myTime) {
                gImg.setColor(Color.WHITE);
                gImg.fillOval(x, y, STONE_SIZE, STONE_SIZE);
                gImg.setColor(Color.BLACK);
                gImg.drawOval(x, y, STONE_SIZE, STONE_SIZE);
                
                map[mx][my] = color;
                if (judgment(new Point(mx, my), color)) {
                    JOptionPane.showMessageDialog(null, "흰 돌이 이겼습니다.");
                }
                myTime = false;
            } else {
                System.out.println("검은 돌을 놓을 차례입니다.");
            }
        }
        repaint();
    }
    
    private boolean judgment(Point p, int color) {
        if (count(p, -1, 0, color) + count(p, 1, 0, color) == 4) return true;
        if (count(p, 0, -1, color) + count(p, 0, 1, color) == 4) return true;
        if (count(p, -1, 1, color) + count(p, 1, -1, color) == 4) return true;
        if (count(p, -1, 1, color) + count(p, -1, -1, color) == 4) return true;
        return false;
    }
    
    private int count(Point p, int dx, int dy, int color) {
        int count = 0;
        for (; (p.x + (count + 1) * dx) >= 0 && (p.x + (count + 1) * dx) <= 18 &&
               (p.y + (count + 1) * dy) >= 0 && (p.y + (count + 1) * dy) <= 18 &&
               map[p.x + (count + 1) * dx][p.y + (count + 1) * dy] == color; count++);
        return count;
    }
    
    public static void main(String[] args) {
        new OmokMini("미니 오목 게임");
    }
}
