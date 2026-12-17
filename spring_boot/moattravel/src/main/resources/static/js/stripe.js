const paymentButton = document.querySelector('#paymentButton');
const paymentForm = document.querySelector('#paymentForm');

// ==========================================
// モック処理（擬似決済ダイアログを表示して予約を確定する）
// ==========================================
paymentButton.addEventListener('click', () => {
    if (confirm('【テスト決済モック】\nセッションID: ' + sessionId + '\n擬似決済を実行して予約を確定しますか？')) {
        paymentForm.submit();
    }
});

// ==========================================
// 本来のStripe決済画面リダイレクト処理
// ==========================================
/*
const stripe = Stripe('Stripeの公開可能キー');

paymentButton.addEventListener('click', () => {
    stripe.redirectToCheckout({
        sessionId: sessionId
    })
});
*/
