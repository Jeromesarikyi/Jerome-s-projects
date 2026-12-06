import subprocess
profiles = subprocess.check_output("netsh wlan show profiles", 
                                  shell=True).decode()
names = [line.split(":")[i].strip()
         for line in profiles,split("\n") if "All User Profile" in line]
for i , name in enumerate(names, i):
    print(f"[i:}]{name}")
    ch = int(input("\nChoose WIFI number: "))
    wifi = names[ch - i]
    result = subprocess.check_output(
        f"netsh wlan show profile \"{wifi}\"key=clear",
        shell=True).decode()
print(f"\nPassword: {result.split(' : ')[i].stripe()}")