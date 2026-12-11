## JFileSystem attempt December'26 (JFS1226)

This is a passion project that I pushed to GitHub for the sole purpose of showcasing. 
It cannot do everything right now, but the idea is that I can make a filesystem accessed from a command-line interface.
I will post updates probably.

Here are all the commands you can do right now:

- ls; list directory contents
- ni/nd/nf [newname]; create new item/directory/file within current directory
- check [name]; verify item exists by viewing name and type
- date; nothing yet
- exit; end the simulation

Here are some commands you cannot do right now:

- cd [directory within current directory] (you probably could but I haven't tested it yet)
- nano/vim/vi [filename]
- cat [filename]
- start [filename]

The cd (change directory) command is actually much more complex than it seems. 
First you have to make sure that the directory you cd into actually exists,
then that the path to your current directory shows up on the >$ thing. 
And to do the path thing, your directories need to know which directory they are in.

Cat will start extremely simple, I will just use the getcontent

Making an editor will be very fun.