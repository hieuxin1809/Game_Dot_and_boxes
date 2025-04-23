# 🟦 Dots and Boxes

**Dots and Boxes** là một trò chơi trí tuệ được phát triển bằng **Java**, chạy trên nền tảng desktop với giao diện đồ họa 2D. Người chơi sẽ lần lượt nối các dấu chấm trên lưới để tạo thành các ô vuông. Người nào tạo được nhiều ô vuông hơn sẽ giành chiến thắng!

---

## 🧠 Mô tả trò chơi

- **Thể loại**: Trí tuệ, Chiến lược  
- **Ngôn ngữ**: Java  
- **Công cụ phát triển**: Visual Studio Code  
- **Nền tảng**: Windows / macOS / Linux (Yêu cầu Java JDK)  
- **Chế độ chơi**:
  - Một người chơi với AI
  - Hai người chơi (local)

---

## ⚙️ Cơ chế chơi

- Người chơi thay phiên nhau vẽ các cạnh (ngang hoặc dọc) nối giữa hai dấu chấm liền kề.
- Nếu một người chơi hoàn thành một hình vuông, họ được ghi điểm và tiếp tục lượt tiếp theo.
- Trò chơi kết thúc khi tất cả các ô vuông đã được lấp đầy.

---

## ✨ Tính năng nổi bật

- Menu chính với các tùy chọn **Play**, **Settings** và **Exit**
- Hỗ trợ **âm thanh**: nhạc nền, hiệu ứng ghi điểm, thắng/thua
- Màn hình kết thúc với hiệu ứng hình ảnh hấp dẫn
- AI thông minh: chiến lược từ dễ đến khó (Greedy, Alpha-Beta)
- Giao diện đẹp, dễ sử dụng, trải nghiệm mượt mà

---

## 🖥️ Yêu cầu hệ thống

- **Hệ điều hành**: Windows / macOS / Linux  
- **Dung lượng**: ~10MB (bao gồm tài nguyên âm thanh & hình ảnh)  
- **Java JDK**: Phiên bản 17 trở lên

---

## 🛠️ Hướng dẫn cài đặt & chạy trong VS Code

1. **Cài Java JDK**  
   Tải tại: [Oracle Java Downloads](https://www.oracle.com/java/technologies/javase-downloads.html)

2. **Cài Visual Studio Code**  
   Tải tại: [VS Code](https://code.visualstudio.com/)

3. **Cài Extension Java**  
   - Cài Extension Pack for Java (by Microsoft)

4. **Chạy chương trình**  
   - Mở thư mục dự án trong VS Code  
   - Mở file `App.java` hoặc `DotsAndBoxes.java`  
   - Nhấn nút ▶️ **Run** hoặc tổ hợp phím `Ctrl + F5`
## 🛠️ Cài Đặt và Chạy Dự Án bằng IntelliJ IDEA

### 1. Tải và Cài IntelliJ IDEA
Để bắt đầu, bạn cần tải và cài đặt **IntelliJ IDEA**. Bạn có thể tải bản **Community** miễn phí từ [đây](https://www.jetbrains.com/idea/download/) (bản miễn phí nếu bạn không sử dụng bản **Ultimate**).

### 2. Mở Dự Án trong IntelliJ IDEA

1. Mở **IntelliJ IDEA**.
2. Chọn **File** > **New** > **Project from Existing Sources**.
3. Duyệt và chọn thư mục chứa mã nguồn của dự án.
4. Chọn định dạng **Java** và nhấn **Next** cho đến khi hoàn tất.

### 3. Cấu Hình SDK (nếu cần)

- Nếu IntelliJ IDEA báo **SDK chưa được thiết lập**:
  1. Vào **File** > **Project Structure** > **Project**.
  2. Chọn **Project SDK** và thiết lập nó thành phiên bản **JDK 17** (hoặc phiên bản JDK bạn đã cài đặt trước đó).

### 4. Chạy Chương Trình

1. Mở file `App.java` hoặc `DotsAndBoxes.java` trong IntelliJ.
2. Nhấn chuột phải vào file đó và chọn **Run 'App.main()'** hoặc nhấn biểu tượng **▶️** ở góc trên cùng bên phải của cửa sổ IntelliJ để chạy chương trình.


---

## 📂 Cấu trúc thư mục

src/ ├── bot/ │ ├── BotStrategy.java │ ├── GreedyBot.java │ ├── HardAlphaBetaBot.java │ └── MediumAlphaBetaBot.java ├── res/ ├── App.java ├── Dot.java ├── DotsAndBoxes.java ├── GameBoard.java ├── GameOverScreen.java ├── GamePanel.java ├── Line.java ├── MainMenuScreen.java ├── Move.java ├── OverlayPanel.java ├── Panel.java ├── RoundedLabel.java ├── SettingsGame.java ├── SettingsPanel.java ├── SoundManager.java └── Square.java


---

## 🎮 Điều khiển

- 🖱 **Chuột trái**: Click để nối hai chấm liền kề.
- 🔁 **Chơi tiếp**: Khi hoàn thành một ô vuông, người chơi được chơi thêm lượt.
- ❌ **Thoát game**: Nhấn nút đóng cửa sổ hoặc chọn "Exit" từ menu chính.

---

## 📋 Menu chính

- **Play**: Bắt đầu trò chơi ở chế độ người hoặc đấu với AI.
- **Settings**: (Tạm thời chưa khả dụng).
- **Exit**: Thoát trò chơi (yêu cầu xác nhận).
- **"?"**: Hiển thị hướng dẫn chơi với hình ảnh minh họa (`instructions.png`).

---

## 🎯 Mục tiêu

- Nối các chấm để tạo thành hình vuông.
- Ghi điểm bằng cách hoàn thành ô vuông.
- Người chơi có nhiều ô vuông hơn sau khi trò chơi kết thúc sẽ chiến thắng.

---

## 👥 Tác giả

**Nhóm phát triển**: *Nhóm 6*
