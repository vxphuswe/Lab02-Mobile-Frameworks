import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';

import 'package:hello_flutter/main.dart';

void main() {
  testWidgets('Counter: up, down, reset', (WidgetTester tester) async {
    await tester.pumpWidget(const HelloApp());

    expect(find.text('0'), findsOneWidget);

    await tester.tap(find.text('+'));
    await tester.pump();
    expect(find.text('1'), findsOneWidget);

    await tester.tap(find.text('−'));
    await tester.pump();
    expect(find.text('0'), findsOneWidget);

    await tester.tap(find.text('+'));
    await tester.tap(find.text('+'));
    await tester.pump();
    await tester.tap(find.widgetWithText(OutlinedButton, 'Reset'));
    await tester.pump();
    expect(find.text('0'), findsOneWidget);
  });
}
