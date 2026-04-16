## 初始化本地Git仓库
   在项目根目录打开终端，执行：

    git init
## 查看分支
    # 查看所有本地分支（当前分支前有 * 标记）
    git branch
    
    # 查看本地分支 + 最后一次提交信息
    git branch -v
    
    # 查看本地分支 + 最后一次提交ID和提交信息
    git branch -vv
    # 查看所有远程分支
    git branch -r
    
    # 查看远程分支 + 详细信息
    git branch -rv

## 切换分支
### 切换到已存在的分支
    # 基本切换
    git checkout 分支名
    
    # 例如：切换到develop分支
    git checkout develop
    
    # 新版本Git推荐使用（功能相同）
    git switch 分支名
### 创建并切换新分支
    # 创建新分支并立即切换过去
    git checkout -b 新分支名
    
    # 例如：创建feature-login分支并切换
    git checkout -b feature-login
    
    # 新版本Git推荐使用
    git switch -c 新分支名
## 添加并提交文件到本地仓库
    # 添加所有文件
    git add .
    
    # 查看添加状态
    git status
    
    # 提交到本地仓库
    git commit -m "Initial commit"
## 推送到远程仓库
    # 首次推送（需要设置上游分支）
    git push -u origin master
    
    # 如果使用main分支
    git push -u origin main
    
    # 或者强制推送（谨慎使用，会覆盖远程内容）
    git push -f origin master

## "拣选"或"摘取"
    # 1. 查看提交历史，找到目标 commit 的哈希值
    git log --oneline
    
    # 2. 切换到想要放入这个提交的目标分支
    git checkout main
    
    # 3. 执行 cherry-pick
    git cherry-pick a1b2c3d