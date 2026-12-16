#!/bin/bash
# Execute various Linux commands on Raspberry Pi terminal
# Run:  chmod +x pi_linux_commands.sh && ./pi_linux_commands.sh
# (works in an isolated folder ~/pi_lab so nothing important is touched)

run() { echo; echo "\$ $*"; "$@"; }
title() { echo; echo "=================== $* ==================="; }

title "pwd / ls / mkdir / cd"
run pwd
run mkdir -p "$HOME/pi_lab"
cd "$HOME/pi_lab" || exit 1
run pwd
run ls -l

title "touch / cat / mv / cp"
run touch file1.txt
echo "Hello Raspberry Pi" > file1.txt
echo "Internet of Things" >> file1.txt
run cat file1.txt
run mv file1.txt notes.txt
run cp notes.txt backup.txt
run ls -l

title "mkdir / rmdir"
run mkdir testdir
run ls -d testdir
run rmdir testdir

title "tar / gzip"
run tar -cvf archive.tar notes.txt backup.txt
run gzip -k archive.tar
run ls -lh
run tar -tvf archive.tar

title "more / less"
seq 1 30 > numbers.txt
echo "\$ more numbers.txt | head -5"; more numbers.txt | head -5
echo "\$ less -FX numbers.txt | head -5"; less -FX numbers.txt | head -5

title "ps"
run ps
echo "\$ ps -aux | head -5"; ps -aux | head -5

title "man"
echo "\$ man ls | head -15"; man ls 2>/dev/null | head -15 || echo "man pages not installed"

title "sudo"
run sudo whoami

title "chown / chgrp"
run ls -l notes.txt
run sudo chown "$USER" notes.txt
run sudo chgrp "$(id -gn)" notes.txt
run ls -l notes.txt

title "cron (scheduling)"
echo "\$ crontab -l"; crontab -l 2>/dev/null || echo "no crontab for $USER"
echo "Example cron entry (runs every minute):  * * * * * echo hello >> \$HOME/pi_lab/cron.log"
echo "Edit with:  crontab -e"

title "ping"
run ping -c 4 8.8.8.8

title "rm (clean up)"
run rm -f notes.txt backup.txt archive.tar archive.tar.gz numbers.txt
run ls -l
cd "$HOME" && rmdir "$HOME/pi_lab" 2>/dev/null
echo; echo "Done."
