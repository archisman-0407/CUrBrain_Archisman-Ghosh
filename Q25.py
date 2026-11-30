import math
def tempPair(temps,target):
    l=0
    r=len(temps)-1

    min_diff=float("inf")
    best_pair=(temps[l],temps[r])

    while l<r:
        current_dif=abs(target-(temps[l]+temps[r]))
        current_sum=temps[l]+temps[r]
        if current_dif<min_diff:
            min_diff=current_dif
            best_pair=(temps[l],temps[r])
        if current_sum==target:
            return best_pair
        elif current_sum<target:
            l+=1
        else:
            r-=1
    return best_pair

n=int(input("Enter number of elements in array\n"))
t=[]
for i in range(n):
    t.append(int(input()))

target=int(input("Enter target temperature"))
print(f"Output {tempPair(t,target)}")

    









