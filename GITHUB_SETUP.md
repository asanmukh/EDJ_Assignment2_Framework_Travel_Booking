# GitHub Setup Guide for Travel Booking Framework

## 📌 Quick Start

This project has been initialized locally with Git and contains the complete Serenity BDD framework. Follow these steps to push it to GitHub.

---

## 🔧 Step-by-Step GitHub Integration

### Step 1: Create Repository on GitHub

1. Go to https://github.com/new
2. **Repository name**: `EDJ_Assignment2_Framework_Travel_Booking`
3. **Description**: `Serenity BDD Cucumber framework for travel booking automation on BlazeDemo`
4. **Visibility**: Select Either Public or Private (as per your preference)
5. **Do NOT** initialize with README, .gitignore, or license (we already have these)
6. Click "Create Repository"

---

### Step 2: Configure Git User (If Not Done)

```bash
# Set your GitHub username and email
git config --global user.name "Your Full Name"
git config --global user.email "your.email@example.com"

# Verify configuration
git config --global --list
```

---

### Step 3: Add Remote Repository

**Option A: HTTPS (Recommended for Quick Start)**

```bash
cd /Users/asanmukh/Documents/ED_Assignment_Automation_Framework/EDJ_Assignment2_Framework/EDJ_Assignment2_Framework_Travel_Booking

git remote add origin https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git

# Verify remote added
git remote -v
```

**Option B: SSH (More Secure, Requires SSH Keys)**

First, generate SSH keys if you don't have them:

```bash
# Generate SSH key pair (press Enter to use default location)
ssh-keygen -t ed25519 -C "your.email@example.com"

# Add SSH key to GitHub:
# 1. Copy the public key:
cat ~/.ssh/id_ed25519.pub

# 2. Go to GitHub Settings > SSH and GPG Keys > New SSH Key
# 3. Paste the copied key and save

# Then use SSH remote:
git remote add origin git@github.com:YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git

# Verify connection
ssh -T git@github.com
```

---

### Step 4: Push to GitHub

```bash
cd /Users/asanmukh/Documents/ED_Assignment_Automation_Framework/EDJ_Assignment2_Framework/EDJ_Assignment2_Framework_Travel_Booking

# Rename branch to main (if not already done)
git branch -M main

# Push initial commit to GitHub
git push -u origin main

# For future pushes, simply use:
git push
```

---

### Step 5: Verify on GitHub

1. Go to your GitHub repository: `https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking`
2. Verify all files are visible
3. Check that `.idea/`, `build/`, `target/`, and `output/` folders are NOT there (protected by .gitignore)

---

## 🔐 If GitHub Asks for Authentication

### For HTTPS (Two-Factor Authentication):

GitHub no longer accepts passwords. Use **Personal Access Token (PAT)**:

1. Go to GitHub Settings > Developer Settings > Personal Access Tokens > Tokens (classic)
2. Click "Generate new token (classic)"
3. Select scopes: `repo` (full control of private repositories)
4. Copy the token (appears only once)
5. Use as password when pushing:

```bash
git push -u origin main
# When prompted for password, paste your Personal Access Token
```

### For SSH:

SSH is more convenient - no password prompts needed after initial setup.

---

## 📝 Common Git Commands

### Check Git Status
```bash
git status
```

### Make Changes and Commit
```bash
# After making code changes:
git add .
git commit -m "Your commit message"
git push
```

### View Commit History
```bash
git log --oneline
```

### Create a New Branch
```bash
git checkout -b feature-branch-name
git push -u origin feature-branch-name
```

---

## ⚠️ Troubleshooting

### Problem: "Fatal: More than one branch named 'main'"

```bash
git branch -D main
git branch -M main
git push -u origin main
```

### Problem: "Permission denied (publickey)" with SSH

Re-add SSH key to ssh-agent:
```bash
ssh-add ~/.ssh/id_ed25519
```

### Problem: Remote Already Exists

```bash
# Remove existing remote
git remote remove origin

# Add new remote
git remote add origin https://github.com/YOUR_USERNAME/EDJ_Assignment2_Framework_Travel_Booking.git
```

### Problem: "Updates were rejected because the tip of your current branch is behind"

```bash
# Pull latest changes first
git pull origin main --rebase

# Then push
git push origin main
```

---

## 🎯 After GitHub Setup

Once pushed to GitHub, you can:

1. **Invite collaborators** to the repository
2. **Set up GitHub Actions** for CI/CD (automated test runs)
3. **Enable branch protection** for main branch
4. **Configure webhooks** for integrations
5. **Use GitHub Issues** for tracking tasks
6. **Enable GitHub Pages** for test reports

---

## 📚 Useful Resources

- GitHub Documentation: https://docs.github.com
- Git Commands Reference: https://git-scm.com/docs
- SSH Key Setup: https://docs.github.com/en/authentication/connecting-to-github-with-ssh
- Personal Access Token: https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/about-authentication-to-github

---

## ✅ Setup Complete!

Your Serenity BDD Travel Booking Framework is now ready for GitHub. 

**Next Steps:**
1. Follow the GitHub setup steps above
2. Verify files on GitHub repository
3. Share repository link with team members
4. (Optional) Set up GitHub Actions for automated test runs
5. Start collaborating! 🚀

For more information, see `README.md` in the project root.

