package main

import "fmt"

func main() {
	var n, sum int
	fmt.Scan(&n)

	a := make([]int, n)
	m := map[string]int{"even": 0, "odd": 0}

	for i := 0; i < n; i++ {
		fmt.Scan(&a[i])
		sum += a[i]
	}

	fmt.Println("Slice:", a)

	for i := 0; i < n/2; i++ {
		a[i], a[n-1-i] = a[n-1-i], a[i]
	}
	fmt.Println("Reverse:", a)

	for _, v := range a {
		if v%2 == 0 {
			m["even"]++
		} else {
			m["odd"]++
		}
	}

	fmt.Println("Sum:", sum)
	fmt.Printf("Average: %.2f\n", float64(sum)/float64(n))
	fmt.Println("Even:", m["even"])
	fmt.Println("Odd:", m["odd"])
}
