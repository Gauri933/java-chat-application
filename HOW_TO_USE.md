# 🎯 **STEP-BY-STEP GUIDE TO USE THE CHAT APPLICATION**

## 📋 **What You Should See:**

### **Server Window:**
- Should show: `Chat Server started on port 12345`
- Should show: `Waiting for clients to connect...`
- Should show: `Type 'quit' to stop the server`

### **Client Window:**
- Modern GUI with blue theme
- Username field (pre-filled with random name)
- Connect/Disconnect buttons
- Sound toggle button
- Chat area (empty initially)
- User list (shows "👥 Online Users")
- Message input field at bottom

---

## 🔧 **HOW TO USE STEP BY STEP:**

### **Step 1: Start Server**
1. Run: `./run-server.bat` or `java -cp bin server.ChatServer`
2. **Wait** until you see: `Chat Server started on port 12345`
3. **Keep this window open** - don't close it!

### **Step 2: Start Client**
1. Run: `./run-client.bat` or `java -cp bin client.ChatClient`
2. You should see the modern GUI window open

### **Step 3: Connect to Server**
1. **Enter a username** (or use the pre-filled one)
2. **Click "🔗 Connect"** button
3. **Wait for connection** - button will show "🔄 Connecting..."
4. **Success indicators:**
   - Status changes to "🟢 Connected"
   - Chat area shows: `✅ Connected to server as: [username]`
   - Your username appears in "👥 Online Users" list

### **Step 4: Start Second Client (Optional)**
1. Run another: `./run-client.bat`
2. **Use a different username**
3. **Click Connect**
4. Both clients should see each other in the user list

### **Step 5: Send Messages**
1. **Type in the message box** at the bottom
2. **Press Enter** or **click "📤 Send"**
3. **Messages should appear** in the chat area with timestamps
4. **Other clients will see** your messages

---

## 🚨 **TROUBLESHOOTING:**

### **❌ "No online users" issue:**
- **Make sure server is running first**
- **Check if you're connected** (status should be "🟢 Connected")
- **Try refreshing** by disconnecting and reconnecting

### **❌ "Message not sending" issue:**
- **Check connection status** - should be "🟢 Connected"
- **Make sure message field is enabled** (not grayed out)
- **Try typing and pressing Enter**
- **Check server window** for error messages

### **❌ "Can't connect" issue:**
- **Make sure server is running** (should show port 12345)
- **Check if port 12345 is free**
- **Try different username** if "username taken" error
- **Check firewall settings**

### **❌ "GUI not responding" issue:**
- **Check if Java process is running**
- **Restart the client** if needed
- **Check console for error messages**

---

## 🎨 **FEATURES TO TRY:**

### **Basic Chat:**
- Type messages and press Enter
- See real-time updates
- View timestamps on messages

### **Commands:**
- `/help` - Show available commands
- `/users` - List online users
- `/pm username message` - Send private message
- `/quit` - Disconnect

### **UI Features:**
- **Sound toggle** (🔊/🔇) - Enable/disable notification sounds
- **User list** - See who's online
- **Status indicator** - Connection status
- **Modern styling** - Professional appearance

---

## 🔍 **DEBUGGING:**

### **Check Console Output:**
- **Server window:** Shows client connections and messages
- **Client window:** Shows connection attempts and errors

### **Common Error Messages:**
- `Connection refused` = Server not running
- `Username taken` = Choose different username
- `Socket closed` = Connection lost

---

## 📞 **NEED HELP?**

If still having issues:
1. **Check all windows are open**
2. **Verify server shows "Chat Server started"**
3. **Try connecting with simple username like "test"**
4. **Check console messages for errors**
5. **Restart everything** if needed

**The key is: SERVER MUST BE RUNNING FIRST!** 🚀
