S = list(input())
count = 0
# print(len(S))
for i in range(0,len(S)):
    if(S[i] == 'C'):
        count += min(len(S) - 1 - i,i) + 1
print(count)
