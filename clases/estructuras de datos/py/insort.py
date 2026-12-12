def insertion_sort_desc(arr):
    for i in range(1, len(arr)):
        key = arr[i]
        j = i - 1
        while j >= 0 and arr[j] < key:  # '<' en lugar de '>'
            arr[j + 1] = arr[j]
            j -= 1
        arr[j + 1] = key
    return arr

nums = [5, 3, 8, 4, 2]
print("Unsorted:", nums)
print("Sorted (nonincreasing):", insertion_sort_desc(nums))