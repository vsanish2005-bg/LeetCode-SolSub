class Solution:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)

        prefix_nums = [0] * (n + 1)
        prefix_cost = [0] * (n + 1)

        for i in range(n):
            prefix_nums[i + 1] = prefix_nums[i] + nums[i]
            prefix_cost[i + 1] = prefix_cost[i] + cost[i]

        dp = [0] * (n + 1)

        # Indices of candidate DP states on the lower convex hull.
        hull = [0] * (n + 1)
        head = 0
        tail = 1
        hull[0] = 0

        for i in range(1, n + 1):
            query_slope = prefix_nums[i] + k

            # The query slopes are strictly increasing, so obsolete
            # candidates can be removed permanently from the front.
            while tail - head >= 2:
                a = hull[head]
                b = hull[head + 1]

                if dp[b] - dp[a] <= query_slope * (prefix_cost[b] - prefix_cost[a]):
                    head += 1
                else:
                    break

            j = hull[head]
            dp[i] = (
                dp[j]
                + prefix_nums[i] * (prefix_cost[i] - prefix_cost[j])
                + k * (prefix_cost[n] - prefix_cost[j])
            )

            # Remove points that make the lower hull non-convex.
            while tail - head >= 2:
                a = hull[tail - 2]
                b = hull[tail - 1]

                left = (dp[b] - dp[a]) * (prefix_cost[i] - prefix_cost[b])
                right = (dp[i] - dp[b]) * (prefix_cost[b] - prefix_cost[a])

                if left >= right:
                    tail -= 1
                else:
                    break

            hull[tail] = i
            tail += 1

        return dp[n]
