<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;
use App\Models\Notification;

class NotificationController extends Controller
{
    //
    // Fetch Unread Notifications (AJAX)
    public function fetchNotifications()
    {
        $notifications = Notification::where('status', 'unread')->orderBy('created_at', 'desc')->get();
        return response()->json($notifications);
    }

    // Mark Notifications as Read
    public function markAsRead(Request $request)
    {
        Notification::whereIn('_id', $request->ids)->update(['status' => 'read']);
        return response()->json(['success' => true]);
    }

}
