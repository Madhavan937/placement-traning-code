'''l=list(map(int,input().split()))
k=l.pop()
g=len(l)
print(g)
print(l[-1])
for i in l:
    print(i,end=" ")'''
    
'''from collections import deque
l=deque()
l.append(1)
l.append(2)
l.append(34)
l.append(4)
l.pop()
print(*l)
s=len(l)
print(s)
print(l[-1])'''


'''from queue import LifoQueue
l=LifoQueue()
l.put(1)
l.put(2)
l.put(3)
print(l.get())
print(l.qsize())
print(*l.queue)'''



from collections import deque
class os:
    s=deque()
    s1=deque()
    def pushes(self,x):
        while(len(self.s)!=0):
            self.s1.append(self.s.pop())
        self.s.append(x)
        while(len(self.s1)!=0):
            self.s.append(self.s1.pop())
    def removes(self):
        if(len(self.s)==0):
            return ;
        self.s.pop()
    def maxi(self):
        if(len(self.s)==0):
            return ;
        return self.s[-1]
    def size(self):
        return len(self.s)
c=os()
c.pushes(1)
c.pushes(2)
c.pushes(3)
c.pushes(4)
print(c.maxi())
print(c.size())
c.removes()
c.removes()
print(c.maxi())
print(c.size())