'''
def Filereader(input_file,target):
    input_file = open(input_file,'r')
    word_list = input_file.read().split()
    word_list.sort()
    templist=[]
    for i in range(0,len(target)):
        for word in word_list:
            if(word[0:i]==target[0:i]):
                templist.append(word)
        word_list.clear()
        word_list= templist.copy()
        if (len(word_list)==1):
            if(word_list[0]==target):
                print("It is found inside the list")
                break
            else:
                notfound(target)
        print("iteration" ,i)
        print(word_list)
        templist.clear()
    
def notfound(target):
    print(target, " was not found in the database  \n")
    
print("Give your filepath")
input_file = input()
print("Give the word to be searched")
target = input()
Filereader(input_file,target)

'''


database = {
    'arson' : 'fire crime ',
    'barbie' : 'plastic doll ',
    'bottle' : 'water container',
}
target = input()
print(database[target])
