H, W = map(int, input().split())

for i in range(1,H + 1):
    for j in range(1, W + 1):
        # 点
        if(H == 1 and W == 1):
            print(0)
        # 線
        elif(H == 1 or W == 1):
            if(i == 1 or i == H):
                print(1)
            else:
                print(2)
        # 四角
        else:
            if(i == 1 and (j == 1 or j == W)) or (i == H and (j == 1 or j == W)):        
                print(2, end = "")
            elif(i == 1 and (1 < j and j < W)) or (i == H and (1 < j and j < W)) or ((j == 1 or j == W) and (1 < i and i < H)):
                print(3, end = "")
            else:
                print(4, end = "")
    print()
    