# How to Upload Your Library Management System to GitHub

## Prerequisites
- Git installed on your computer (download from https://git-scm.com/)
- A GitHub account (create one at https://github.com/)

## Step-by-Step Instructions

### 1. Create a New Repository on GitHub

1. Log in to your GitHub account
2. Click the "+" icon in the top right corner
3. Select "New repository"
4. Fill in the repository details:
   - Repository name: `Library-Management-System` (or your preferred name)
   - Description: "A Java Swing-based desktop application for managing library operations"
   - Choose "Public" or "Private"
   - **Do NOT** initialize with README, .gitignore, or license (we already have these)
5. Click "Create repository"

### 2. Initialize Git in Your Project Folder

Open your terminal/command prompt and navigate to your project directory:

```bash
cd path/to/Library-Management-System
```

Initialize Git repository:

```bash
git init
```

### 3. Add All Files to Git

Add all your project files to the staging area:

```bash
git add .
```

### 4. Make Your First Commit

Commit your files with a message:

```bash
git commit -m "Initial commit: Library Management System"
```

### 5. Connect to GitHub Repository

Link your local repository to GitHub (replace `yourusername` with your actual GitHub username):

```bash
git remote add origin https://github.com/yourusername/Library-Management-System.git
```

### 6. Push Your Code to GitHub

Push your code to the main branch:

```bash
git branch -M main
git push -u origin main
```

You may be prompted to enter your GitHub credentials.

### 7. Verify Upload

1. Go to your GitHub repository in your browser
2. Refresh the page
3. You should see all your files uploaded!

## Alternative: Using GitHub Desktop

If you prefer a graphical interface:

1. Download and install GitHub Desktop (https://desktop.github.com/)
2. Open GitHub Desktop
3. Click "File" → "Add Local Repository"
4. Select your project folder
5. Click "Publish repository"
6. Choose repository name and visibility
7. Click "Publish Repository"

## Common Issues & Solutions

### Authentication Error
If you get an authentication error, you may need to:
- Use a Personal Access Token instead of password
- Set up SSH keys

### Permission Denied
- Make sure you have the correct repository URL
- Check that you own the repository or have write access

### Files Not Uploading
- Check your .gitignore file to ensure you're not accidentally ignoring needed files
- Use `git status` to see which files are tracked

## Future Updates

To push future changes to GitHub:

```bash
git add .
git commit -m "Description of changes"
git push
```

## Useful Git Commands

- `git status` - Check current status of your repository
- `git log` - View commit history
- `git diff` - See changes made to files
- `git pull` - Pull latest changes from GitHub
- `git clone [url]` - Clone a repository from GitHub

## Getting Help

- GitHub Documentation: https://docs.github.com/
- Git Documentation: https://git-scm.com/doc
- GitHub Community: https://github.community/

---

**Congratulations!** Your Library Management System is now on GitHub! 🎉
