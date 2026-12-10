#File Input Command: Get-Content test1.txt | python .\BingoCheck.py
import sys  

#straight bingo check function
def normalCheck(bingoCard, calledNums, patternCard, markedCard):
    lastNum = calledNums[-1]
    lastNumBingo = False

    for row in range(5):
        for col in range(5):

            if patternCard[row][col] == 1:
                if not markedCard[row][col]:
                    print("NO BINGO")
                    return
            
            elif patternCard[row][col] != 0:
                print("INPUT ERROR")
                return

    for row in range(5):
        for col in range(5):

            if bingoCard[row][col] == lastNum and patternCard[row][col] == 1:
                lastNumBingo = True

    if lastNumBingo:
        print("VALID BINGO")
    else:
        print("NO BINGO")

#Crazy bingo check function
def crazyCheck(bingoCard, calledNums, patternCard, markedCard):
    lastNum = calledNums[-1]
    patternBingo = True

    for _ in range(4):

        for row in range(5):
            for col in range(5):

                if patternCard[row][col] == 4:
                    if not markedCard[row][col]:
                        patternBingo = False

                elif patternCard[row][col] != 0:
                    print("INPUT ERROR")
                    return

        if patternBingo:
            for row in range(5):
                for col in range(5):

                    if bingoCard[row][col] == lastNum and patternCard[row][col] == 4:
                        print("VALID BINGO")
                        return

        patternCard = rotatePattern(patternCard)
        patternBingo = True

    print("NO BINGO")

#Pattern rotation function
def rotatePattern(patternCard):

    newPattern = [[0 for _ in range(5)] for _ in range(5)]

    for row in range(5):
        for col in range(5):
            newPattern[col][4 - row] = patternCard[row][col]
    
    return newPattern

     
def main(firstLine):

    #Input Handling
    isStraightBingo = False
    isCrazyBingo = False
    inputError = False

    line = firstLine.strip().split()

    #Read the pattern card from input
    patternCard = []
    for row in range(5):

        if row != 0:
            line = sys.stdin.readline().strip().split()

        patternCard.append(line)

        #check to make sure there are 5 values in each row
        if len(patternCard[row]) != 5:
            inputError = True
            continue

        #make sure given values can be turned into integers/check pattern
        try:
            patternCard[row] = [int(x) for x in patternCard[row]]
            for col in range(5):
                if patternCard[row][col] == 1:
                    isStraightBingo = True
                elif patternCard[row][col] == 4:
                    isCrazyBingo = True
                elif patternCard[row][col] != 0:
                    inputError = True     

        except ValueError:
            inputError = True   

    if isStraightBingo and isCrazyBingo:
        inputError = True



    sys.stdin.readline()  # Skip the empty line

    #Take in the called numbers from input
    calledNums = []
    line = sys.stdin.readline().strip().split()

    if len(line) > 75 or len(line) < 1:
        inputError = True

    for num in line:

        #first check if the input is in XX format
        if len(num) != 2:
            inputError = True
            continue

        try:
        
            calledNums.append(int(num))

            #check to for number being in the right range
            if not (1 <= calledNums[-1] <= 75):
                inputError = True

        except ValueError:
            inputError = True

    sys.stdin.readline()  # Skip the empty line

    #take in card input
    bingoCard = []
    freeCount = 0
    for row in range(5):
        line = sys.stdin.readline().strip().split()
        bingoCard.append(line)

        if len(bingoCard[row]) != 5: 
            inputError = True 
            continue 

        if len([num for num in bingoCard[row] if len(num) != 2]) > 0:
            inputError = True
            continue

        try:
            bingoCard[row] = [int(num) for num in bingoCard[row]]
            for col in range(5):

                #check free spot
                if bingoCard[row][col] == 0:
                    freeCount += 1

                #verify column values are in the correct range
                if col == 0:
                    if not (1 <= bingoCard[row][col] <= 15):
                        inputError = True
                if col == 1:
                    if not (16 <= bingoCard[row][col] <= 30):
                        inputError = True
                if col == 2:
                    if not ((31 <= bingoCard[row][col] <= 45 ) or bingoCard[row][col] == 0):
                        inputError = True
                if col == 3:
                    if not (46 <= bingoCard[row][col] <= 60):
                        inputError = True
                if col == 4:
                    if not (61 <= bingoCard[row][col] <= 75):
                        inputError = True

        except ValueError:
            inputError = True

    if freeCount == 0 or freeCount > 1:
        inputError = True

    if inputError:
        print("INPUT ERROR")
        return

    #marked list
    markedCard = [[False for _ in range(5)] for _ in range(5)]

    for row in range(5):
        for col in range(5):
            if bingoCard[row][col] == 0:
                markedCard[row][col] = True
            else:
                if bingoCard[row][col] in calledNums:
                    markedCard[row][col] = True

    if isStraightBingo:
        normalCheck(bingoCard, calledNums, patternCard, markedCard)
    elif isCrazyBingo:
        crazyCheck(bingoCard, calledNums, patternCard, markedCard)
    else:
        print("INPUT ERROR")



while True:

    line = sys.stdin.readline().strip()

    if(line == ""):
        break
    
    main(line)