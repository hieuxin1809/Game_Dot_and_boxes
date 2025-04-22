Dot and Boxes
Dot and Boxes là một trò chơi trí tuệ được phát triển bằng Java, chạy trên nền tảng desktop với giao diện đồ họa 2D. Người chơi sẽ lần lượt nối các dấu chấm trên lưới để tạo thành các hình vuông. Người nào tạo được nhiều ô vuông hơn sẽ chiến thắng!

Mô tả trò chơi:
Thể loại: Trí tuệ, chiến lược.
Ngôn ngữ: Java
Công cụ phát triển: Visual Studio Code
Nền tảng: Windows, macOS, Linux (yêu cầu Java JDK)
Chế độ chơi:
Một người chơi với AI
Hai người chơi (local)

Cơ chế:
Người chơi lần lượt vẽ các cạnh (ngang hoặc dọc) nối giữa hai dấu chấm liền kề.
Ai hoàn thiện được một hình vuông sẽ được ghi điểm và đi tiếp lượt tiếp theo.
Trò chơi kết thúc khi không còn ô nào có thể được tạo ra.

Tính năng:
Menu chính với các tùy chọn Play, Settings, và Exit.
Hỗ trợ âm thanh (nhạc nền, hiệu ứng bắn, phá hủy, thắng/thua).
Màn hình chiến thắng/thua với hình ảnh xe tăng.
AI thông minh với khả năng phát hiện, tấn công, và tránh tường.

Yêu cầu hệ thống:
Python: 3.8 hoặc cao hơn.
Pygame: Phiên bản mới nhất (pip install pygame).
Hệ điều hành: Windows, macOS, hoặc Linux.
Dung lượng: Khoảng 10MB (bao gồm tài nguyên âm thanh và hình ảnh).

🛠️ Cài đặt và chạy trong VS Code:
1. Cài đặt Java:
Tải và cài đặt Java JDK (nên dùng JDK 17 hoặc mới hơn):
https://www.oracle.com/java/technologies/javase-downloads.html

2. Cài đặt VS Code và tiện ích mở rộng:
Cài đặt VS Code từ: https://code.visualstudio.com/
Cài extension: Extension Pack for Java (của Microsoft)

3. Chạy chương trình:
Mở thư mục dự án trong VS Code.
Mở file Main.java.
Bấm nút Run (hoặc nhấn Ctrl + F5) để chạy chương trình.

4. Cấu trúc thư mục:
Đảm bảo các thư mục và file sau tồn tại:
src/
├── bot/
│   ├── BotStrategy.java
│   ├── GreedyBot.java
│   ├── HardAlphaBetaBot.java
│   └── MediumAlphaBetaBot.java
├── res/
├── App.java
├── Dot.java
├── DotsAndBoxes.java
├── GameBoard.java
├── GameOverScreen.java
├── GamePanel.java
├── Line.java
├── MainMenuScreen.java
├── Move.java
├── OverlayPanel.java
├── Panel.java
├── RoundedLabel.java
├── SettingsGame.java
├── SettingsPanel.java
├── SoundManager.java
└── Square.java

🎮 Điều khiển:
Chuột trái: Click vào hai chấm gần nhau để nối đường kẻ.
Chơi tiếp: Người chơi có thể tiếp tục lượt nếu hoàn thành được ô vuông.
Kết thúc: Hiện kết quả sau khi bảng được lấp đầy.
Thoát game: Nhấn nút đóng cửa sổ hoặc chọn "Exit" từ menu.

📋 Menu chính
Play: Bắt đầu trò chơi Dots and Boxes với chế độ người chơi hoặc đấu với máy.
Settings: (Chưa được triển khai đầy đủ trong phiên bản hiện tại).

🎯 Mục tiêu
Hoàn thành nhiều ô vuông hơn đối thủ bằng cách nối các chấm lại với nhau.
Người chơi sẽ lần lượt vẽ đường thẳng giữa hai chấm liền kề theo chiều ngang hoặc dọc.
Khi vẽ được cạnh cuối cùng để tạo thành hình vuông, người chơi đó sẽ ghi điểm và được đi tiếp.
Trò chơi kết thúc khi tất cả các ô vuông được lấp đầy.
Người chiến thắng là người có số ô vuông nhiều hơn sau khi trò chơi kết thúc.

Tác giả
Nhóm phát triển: Nhóm Ò.
