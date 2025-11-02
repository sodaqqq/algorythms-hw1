import pandas as pd
import matplotlib.pyplot as plt
import numpy as np

ds_data = {
    "N": [100, 1000, 10000],
    "ArrayList_ops": [1242836, 115646, 10359],
    "HashMap_ops": [2199346, 292013, 41722],
    "Optimized_ops": [18368123, 2918181, 666150],
    "ArrayList_mem": [0.01, 0.01, 0.04],
    "HashMap_mem": [0.02, 0.14, 0.83],
    "Optimized_mem": [0.03, 0.23, 1.38]
}

sort_data = {
    "Standard_sort_ms": 1807.312,
    "BST_sort_ms": 2127.909
}

df = pd.DataFrame(ds_data)

fig = plt.figure(figsize=(16, 10))

ax1 = plt.subplot(2, 3, 1)
x = np.arange(len(df['N']))
width = 0.25
ax1.bar(x - width, df['ArrayList_ops'], width, label='ArrayList', alpha=0.8, color='#2ecc71')
ax1.bar(x, df['HashMap_ops'], width, label='HashMap', alpha=0.8, color='#3498db')
ax1.bar(x + width, df['Optimized_ops'], width, label='Optimized', alpha=0.8, color='#e74c3c')
ax1.set_xlabel('Data Size (N)', fontsize=10)
ax1.set_ylabel('Operations in 10 seconds', fontsize=10)
ax1.set_title('Operations Performance (Log Scale)', fontsize=12, fontweight='bold')
ax1.set_xticks(x)
ax1.set_xticklabels(df['N'])
ax1.set_yscale('log')
ax1.legend()
ax1.grid(axis='y', alpha=0.3)

ax2 = plt.subplot(2, 3, 2)
ax2.bar(x - width, df['ArrayList_ops'], width, label='ArrayList', alpha=0.8, color='#2ecc71')
ax2.bar(x, df['HashMap_ops'], width, label='HashMap', alpha=0.8, color='#3498db')
ax2.bar(x + width, df['Optimized_ops'], width, label='Optimized', alpha=0.8, color='#e74c3c')
ax2.set_xlabel('Data Size (N)', fontsize=10)
ax2.set_ylabel('Operations in 10 seconds', fontsize=10)
ax2.set_title('Operations Performance (Linear Scale)', fontsize=12, fontweight='bold')
ax2.set_xticks(x)
ax2.set_xticklabels(df['N'])
ax2.legend()
ax2.grid(axis='y', alpha=0.3)

ax3 = plt.subplot(2, 3, 3)
ax3.bar(x - width, df['ArrayList_mem'], width, label='ArrayList', alpha=0.8, color='#2ecc71')
ax3.bar(x, df['HashMap_mem'], width, label='HashMap', alpha=0.8, color='#3498db')
ax3.bar(x + width, df['Optimized_mem'], width, label='Optimized', alpha=0.8, color='#e74c3c')
ax3.set_xlabel('Data Size (N)', fontsize=10)
ax3.set_ylabel('Memory Usage (MB)', fontsize=10)
ax3.set_title('Memory Consumption', fontsize=12, fontweight='bold')
ax3.set_xticks(x)
ax3.set_xticklabels(df['N'])
ax3.legend()
ax3.grid(axis='y', alpha=0.3)

ax4 = plt.subplot(2, 3, 4)
ax4.plot(df['N'], df['ArrayList_ops'], marker='o', linewidth=2, markersize=8, 
         label='ArrayList', color='#2ecc71')
ax4.plot(df['N'], df['HashMap_ops'], marker='s', linewidth=2, markersize=8, 
         label='HashMap', color='#3498db')
ax4.plot(df['N'], df['Optimized_ops'], marker='^', linewidth=2, markersize=8, 
         label='Optimized', color='#e74c3c')
ax4.set_xlabel('Data Size (N)', fontsize=10)
ax4.set_ylabel('Operations in 10 seconds', fontsize=10)
ax4.set_title('Operations Scalability', fontsize=12, fontweight='bold')
ax4.set_xscale('log')
ax4.set_yscale('log')
ax4.legend()
ax4.grid(True, alpha=0.3)

ax5 = plt.subplot(2, 3, 5)
sort_names = ['Standard Sort', 'BST Sort']
sort_times = [sort_data['Standard_sort_ms'], sort_data['BST_sort_ms']]
colors = ['#9b59b6', '#f39c12']
bars = ax5.bar(sort_names, sort_times, color=colors, alpha=0.8, width=0.6)
ax5.set_ylabel('Time (milliseconds)', fontsize=10)
ax5.set_title('Sorting Algorithm Performance', fontsize=12, fontweight='bold')
ax5.grid(axis='y', alpha=0.3)
# Add value labels on bars
for bar, time in zip(bars, sort_times):
    height = bar.get_height()
    ax5.text(bar.get_x() + bar.get_width()/2., height,
             f'{time:.1f} ms', ha='center', va='bottom', fontsize=9)

ax6 = plt.subplot(2, 3, 6)
arraylist_eff = df['ArrayList_ops'] / df['ArrayList_mem']
hashmap_eff = df['HashMap_ops'] / df['HashMap_mem']
optimized_eff = df['Optimized_ops'] / df['Optimized_mem']
ax6.plot(df['N'], arraylist_eff, marker='o', linewidth=2, markersize=8, 
         label='ArrayList', color='#2ecc71')
ax6.plot(df['N'], hashmap_eff, marker='s', linewidth=2, markersize=8, 
         label='HashMap', color='#3498db')
ax6.plot(df['N'], optimized_eff, marker='^', linewidth=2, markersize=8, 
         label='Optimized', color='#e74c3c')
ax6.set_xlabel('Data Size (N)', fontsize=10)
ax6.set_ylabel('Operations per MB', fontsize=10)
ax6.set_title('Memory Efficiency', fontsize=12, fontweight='bold')
ax6.set_xscale('log')
ax6.set_yscale('log')
ax6.legend()
ax6.grid(True, alpha=0.3)

plt.tight_layout()
plt.savefig('performance_comparison.png', dpi=300, bbox_inches='tight')
plt.show()

print("=" * 70)
print("PERFORMANCE SUMMARY")
print("=" * 70)
print("\n1. OPERATIONS IN 10 SECONDS:")
for n in df['N']:
    row = df[df['N'] == n].iloc[0]
    print(f"\n   N = {n}:")
    print(f"      ArrayList:  {row['ArrayList_ops']:>10,} ops")
    print(f"      HashMap:    {row['HashMap_ops']:>10,} ops")
    print(f"      Optimized:  {row['Optimized_ops']:>10,} ops")

print("\n2. MEMORY USAGE (MB):")
for n in df['N']:
    row = df[df['N'] == n].iloc[0]
    print(f"\n   N = {n}:")
    print(f"      ArrayList:  {row['ArrayList_mem']:>6.2f} MB")
    print(f"      HashMap:    {row['HashMap_mem']:>6.2f} MB")
    print(f"      Optimized:  {row['Optimized_mem']:>6.2f} MB")

print("\n3. SORTING ALGORITHMS:")
print(f"      Standard Sort: {sort_data['Standard_sort_ms']:>8.2f} ms")
print(f"      BST Sort:      {sort_data['BST_sort_ms']:>8.2f} ms")
print(f"      Difference:    {sort_data['BST_sort_ms'] - sort_data['Standard_sort_ms']:>8.2f} ms")
print(f"      BST is {((sort_data['BST_sort_ms'] / sort_data['Standard_sort_ms']) - 1) * 100:.1f}% slower")

print("\n" + "=" * 70)