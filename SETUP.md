# Set up your machine

Do this **before the first session**. It takes about 30 minutes, most of it downloads. Work through the
checklist from top to bottom: each step says how to install the tool, then how to check that it works.

Stuck? See [If something fails](#if-something-fails) at the end, or bring your laptop 15 minutes early to the
first session.

## Checklist

- [ ] 1. A GitHub account
- [ ] 2. Git
- [ ] 3. Java (JDK 17 or newer)
- [ ] 4. An editor: IntelliJ IDEA or VS Code
- [ ] 5. A way to send HTTP requests: `curl` (and optionally Postman)
- [ ] 6. The final check: clone and build ShopCentral

---

## 1. A GitHub account

1. Sign up at <https://github.com/signup> (free). Pick a username you are happy to show an employer.
2. Turn on two-factor authentication: **Settings → Password and authentication → Enable two-factor
   authentication**.

**Check:** you can sign in at <https://github.com>.

## 2. Git

| Your system | Install |
|---|---|
| Windows | Download **Git for Windows** from <https://git-scm.com/download/win> and keep every default. It also installs **Git Bash**, the terminal we use on Windows. |
| macOS | Open Terminal and run `xcode-select --install`, or `brew install git` if you use Homebrew. |
| Linux | `sudo apt install git` (Ubuntu, Debian) or `sudo dnf install git` (Fedora). |

Then tell Git who you are, using the e-mail of your GitHub account:

```bash
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
git config --global init.defaultBranch main
```

**Check:**

```bash
git --version
```

You see `git version 2.x`. (Windows: run this and every later command in **Git Bash**.)

## 3. Java (JDK 17 or newer)

You need a **JDK** (with the compiler, `javac`), not only a JRE. We recommend Eclipse Temurin 17 or 21.

| Your system | Install |
|---|---|
| Windows | Download the **.msi** installer from <https://adoptium.net>. During setup, turn on **Set JAVA_HOME variable** and **Add to PATH**. |
| macOS | Download the **.pkg** from <https://adoptium.net>, or `brew install --cask temurin@17`. |
| Linux | `sudo apt install openjdk-17-jdk` (Ubuntu, Debian) or `sudo dnf install java-17-openjdk-devel` (Fedora). |

Close the terminal and open a new one, so it sees the new Java.

**Check:**

```bash
java -version
javac -version
```

Both show **17 or newer**, and the same number.

## 4. An editor

Choose one.

- **IntelliJ IDEA Community Edition** (recommended, free): <https://www.jetbrains.com/idea/download/>. Scroll
  down to *Community Edition*.
- **VS Code**: <https://code.visualstudio.com>. Then install two extensions from the Extensions panel:
  **Extension Pack for Java** (by Microsoft) and **REST Client** (by Huachao Mao).

**Check:** the editor opens. You open the project in step 6.

## 5. curl and Postman

`curl` sends HTTP requests from the terminal. It is already installed on macOS, Linux and Windows 10 or newer.

**Check:**

```bash
curl --version
```

You see `curl 7.x` or `curl 8.x`.

**Optional:** [Postman](https://www.postman.com/downloads/), if you prefer a window to a terminal. Every `curl`
command in the guides can be pasted into Postman with **Import → Raw text**.

## 6. The final check: clone and build ShopCentral

In your terminal (Git Bash on Windows):

```bash
cd ~
git clone https://github.com/deesha-tech/shopcentral-dec-2026-foundations.git shopcentral
cd shopcentral
./mvnw verify
```

On Windows you can also use PowerShell or Command Prompt with `mvnw.cmd verify` instead of `./mvnw verify`.

The first build downloads Maven and the libraries, so give it a few minutes. It must end with:

```
[INFO] BUILD SUCCESS
```

Most tests show as **skipped**. That is expected: each one is switched on during the session that builds it.

Then open the `shopcentral` folder in your editor:

- **IntelliJ IDEA:** **File → Open**, choose the `shopcentral` folder, then **Trust Project**.
- **VS Code:** **File → Open Folder**, choose `shopcentral`, then **Yes, I trust the authors**.

Wait until the editor has finished importing the project (watch the progress bar at the bottom). You should be
able to open `src/main/java/com/shopcentral/monolith/ShopCentralApplication.java` without red errors.

**All six steps worked? You are ready.**

---

## If something fails

| What you see | What to do |
|---|---|
| `git: command not found` or `java: command not found` | The tool is not installed, or the terminal was open during the install. Install it, then open a new terminal. |
| `javac: command not found`, but `java` works | You have a JRE, not a JDK. Install the JDK from step 3. |
| `java -version` shows `1.8` or `11` | An older Java comes first. Windows: reinstall Temurin with **Set JAVA_HOME** turned on. macOS: `export JAVA_HOME=$(/usr/libexec/java_home -v 17)`. Then open a new terminal. |
| `./mvnw: Permission denied` | Run `chmod +x mvnw` once, then `./mvnw verify` again. |
| `release version 17 not supported` | Maven runs on an older Java. Run `./mvnw -v` to see which, and fix `JAVA_HOME` as above. |
| The clone or the build hangs, or says `Could not resolve host` or `Connection timed out` | Your network blocks GitHub or Maven Central (common on office networks). Try a phone hotspot or your home network once. The downloads are only needed the first time. |
| The editor shows red errors everywhere after opening | Wait for the import to finish. Then make sure the editor uses the same JDK as `java -version`. IntelliJ: **File → Project Structure → SDK**. VS Code: **Java: Configure Java Runtime**. |

Still stuck? Write in the batch group with a screenshot of the full error, or come 15 minutes early to the first
session.
