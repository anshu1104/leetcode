# Read from the file words.txt and output the word frequency list to stdout.
cat words.txt | tr -s ' ' '\n' | sort | uniq -c | sort -rn | awk '{print $2, $1}'

# cat words.txt
#  File ka content read karta hai

# tr -s ' ' '\n'
#  Spaces → newline (har word alag line me)
#  -s = multiple spaces ko ek treat karega

# sort
#  Words ko alphabetically sort karta hai

# uniq -c
#  same consecutive words ka count karta hai
#  Important: ye tabhi kaam karega jab data sorted ho 

# sort -rn
# reverse numeric sort (frequency ke basis pe)
# -r → reverse (descending)
# -n → number ke basis pe sort

# awk '{print $2, $1}'
#  Output ka format change karta hai
# $1 = count
# $2 = word
# Swap kar diya