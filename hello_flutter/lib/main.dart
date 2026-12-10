import 'package:flutter/material.dart';

// TODO: đổi thành họ tên và mã sinh viên của bạn
const studentName = 'Võ Xuân Phú';
const studentId = '24090006';

void main() => runApp(const HelloApp());

class HelloApp extends StatelessWidget {
  const HelloApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Hello Flutter',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.teal),
      ),
      home: const CounterPage(),
    );
  }
}

/// StatefulWidget: state (_count) nằm trong State, thay đổi bằng setState().
class CounterPage extends StatefulWidget {
  const CounterPage({super.key});

  @override
  State<CounterPage> createState() => _CounterPageState();
}

class _CounterPageState extends State<CounterPage> {
  int _count = 0;

  void _increment() => setState(() => _count++);

  // Bonus: không cho giá trị âm
  void _decrement() {
    if (_count > 0) setState(() => _count--);
  }

  void _reset() => setState(() => _count = 0);

  @override
  Widget build(BuildContext context) {
    final textTheme = Theme.of(context).textTheme;

    return Scaffold(
      appBar: AppBar(title: const Text('Lab 02 – Flutter')),
      body: SafeArea(
        child: Center(
          child: Padding(
            padding: const EdgeInsets.all(24),
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                Text(
                  'Hello World – Flutter',
                  style: textTheme.headlineMedium
                      ?.copyWith(fontWeight: FontWeight.bold),
                  textAlign: TextAlign.center,
                ),
                const SizedBox(height: 8),
                Text(studentName, style: textTheme.titleMedium),
                Text('MSSV: $studentId', style: textTheme.bodyLarge),
                const SizedBox(height: 40),

                // Bonus: nhấn giữ con số để reset
                GestureDetector(
                  onLongPress: _reset,
                  child: Text(
                    '$_count',
                    style: textTheme.displayLarge
                        ?.copyWith(fontWeight: FontWeight.bold, fontSize: 96),
                  ),
                ),
                Text('Nhấn giữ con số để reset', style: textTheme.bodySmall),
                const SizedBox(height: 40),

                Row(
                  mainAxisAlignment: MainAxisAlignment.center,
                  children: [
                    FilledButton(
                      onPressed: _count > 0 ? _decrement : null,
                      child: const Text('−', style: TextStyle(fontSize: 24)),
                    ),
                    const SizedBox(width: 16),
                    OutlinedButton(
                      onPressed: _reset,
                      child: const Text('Reset', style: TextStyle(fontSize: 18)),
                    ),
                    const SizedBox(width: 16),
                    FilledButton(
                      onPressed: _increment,
                      child: const Text('+', style: TextStyle(fontSize: 24)),
                    ),
                  ],
                ),
              ],
            ),
          ),
        ),
      ),
    );
  }
}
