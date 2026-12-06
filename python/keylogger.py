from pynput import keyboard
def on_press(key):
    with open("log.txt", "a") as f:
        f.write(str(key))

with keyboard.listener(on_press=on_press) as listener:
    listener.join()