<div class="modal-header text-center">
 <h3>You're Idle</h3>
 <div idle-countdown="countdown" ng-init="countdown=10">
  You'll be logged out in
  <b>{{countdown}}</b>
  second(s)
 </div>
</div>
<div class="modal-body text-center">
 <button class="btn btn-success" ng-click="ok()">Keep Alive</button>
 <a class="btn btn-danger" href="logout">Logout</a>
</div>
