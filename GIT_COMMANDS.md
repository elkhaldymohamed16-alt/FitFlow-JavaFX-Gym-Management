# 🚀 Quick Git Commands Reference

## First Time Setup (Run Once)

```powershell
# Navigate to project directory
cd c:\FitFlow_Project\FitFlow

# Configure Git (replace with your details)
git config --global user.name "Mohamed Elkhaldy"
git config --global user.email "your.email@example.com"

# Initialize repository
git init

# Add all files
git add .

# First commit
git commit -m "Initial commit: Complete FitFlow gym management system

Features:
- MVC architecture with DAO pattern
- JavaFX UI with FXML and custom CSS
- PostgreSQL integration with HikariCP
- Background thread for membership expiration tracking
- Full CRUD operations for members and coaches
- Authentication and session management
- Real-time statistics dashboard with charts
- Comprehensive professional documentation"

# Link to GitHub repository
git remote add origin https://github.com/elkhaldymohamed16-alt/FitFlow-JavaFX-Gym-Management.git

# Rename branch to main
git branch -M main

# Push to GitHub
git push -u origin main
```

---

## If You Need to Make Changes Later

### After editing files

```powershell
# Check what changed
git status

# See detailed changes
git diff

# Add specific file
git add README.md

# Or add all changes
git add .

# Commit changes
git commit -m "Update: Brief description of what you changed"

# Push to GitHub
git push origin main
```

---

## Common Commands

### Check repository status
```powershell
git status
```

### View commit history
```powershell
git log --oneline
```

### Undo changes (before commit)
```powershell
git checkout -- filename.java
```

### Remove file from staging
```powershell
git reset filename.java
```

---

## Troubleshooting

### Remote repository not found
```powershell
git remote -v
git remote set-url origin https://github.com/elkhaldymohamed16-alt/FitFlow-JavaFX-Gym-Management.git
```

### Authentication issues
```powershell
# Use GitHub Personal Access Token instead of password
# Create token at: https://github.com/settings/tokens
```

### Large files rejected
```powershell
# Remove cached files
git rm -r --cached target/
git commit -m "Remove build artifacts"
git push origin main
```

---

## Quick Verification

### Before pushing, verify:
```powershell
# Check ignored files are not included
git status

# You should NOT see:
# - target/
# - .idea/
# - *.class
# - out/
```

---

## 🎯 All-in-One Command

Copy and paste this entire block (replace email):

```powershell
cd c:\FitFlow_Project\FitFlow
git init
git config user.name "Mohamed Elkhaldy"
git config user.email "your.email@example.com"
git add .
git commit -m "Initial commit: Complete FitFlow gym management system with professional documentation"
git remote add origin https://github.com/elkhaldymohamed16-alt/FitFlow-JavaFX-Gym-Management.git
git branch -M main
git push -u origin main
```

---

**Done! Your project is now on GitHub! 🎉**

Visit: https://github.com/elkhaldymohamed16-alt/FitFlow-JavaFX-Gym-Management
