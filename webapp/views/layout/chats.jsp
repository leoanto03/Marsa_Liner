<!-- right col -->
<div class="col w-md bg-white-only b-l bg-auto no-border-xs">
 <tabset class="nav-tabs-alt" justified="true"> <tab> <tab-heading> <i
  class="glyphicon glyphicon-user text-md text-muted wrapper-sm"></i> </tab-heading>
 <div class="wrapper-md">
  <div class="m-b-sm text-md">Members Online</div>
  <ul class="list-group no-bg no-borders pull-in">
   <li class="list-group-item">
    <a herf class="pull-left thumb-sm avatar m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
     <i class="on b-white bottom"></i>
    </a>
    <div class="clear">
     <div>
      <a href>Chris Fox</a>
     </div>
     <small class="text-muted">Designer, Blogger</small>
    </div>
   </li>
   <li class="list-group-item">
    <a herf class="pull-left thumb-sm avatar m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
     <i class="on b-white bottom"></i>
    </a>
    <div class="clear">
     <div>
      <a href>Mogen Polish</a>
     </div>
     <small class="text-muted">Writter, Mag Editor</small>
    </div>
   </li>
   <li class="list-group-item">
    <a herf class="pull-left thumb-sm avatar m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
     <i class="busy b-white bottom"></i>
    </a>
    <div class="clear">
     <div>
      <a href>Joge Lucky</a>
     </div>
     <small class="text-muted">Art director, Movie Cut</small>
    </div>
   </li>
   <li class="list-group-item">
    <a herf class="pull-left thumb-sm avatar m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
     <i class="away b-white bottom"></i>
    </a>
    <div class="clear">
     <div>
      <a href>Folisise Chosielie</a>
     </div>
     <small class="text-muted">Musician, Player</small>
    </div>
   </li>
   <li class="list-group-item">
    <a herf class="pull-left thumb-sm avatar m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
     <i class="away b-white bottom"></i>
    </a>
    <div class="clear">
     <div>
      <a href>Aron Gonzalez</a>
     </div>
     <small class="text-muted">Designer</small>
    </div>
   </li>
  </ul>
 </div>
 </tab> <tab> <tab-heading> <i class="glyphicon glyphicon-comment text-md text-muted wrapper-sm"></i> </tab-heading>
 <div class="wrapper-md" ng-show="!showChatDetails">
  <div class="m-b-sm text-md">Recent Chat</div>
  <ul class="list-group no-borders pull-in auto recent-chat-list">
   <li class="list-group-item" ng-click="showChatDetails=true">
    <span class="pull-left thumb-sm m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
    </span>
    <a href class="text-muted">
     <i class="fa fa-comment-o pull-right m-t-sm text-sm"></i>
    </a>
    <div class="clear">
     <div>
      <a href="">Chris Fox</a>
     </div>
     <small class="text-muted">about 2 minutes ago</small>
    </div>
   </li>
   <li class="list-group-item" ng-click="showChatDetails=true">
    <span class="pull-left thumb-sm m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
    </span>
    <a href class="text-muted">
     <i class="fa fa-comment-o pull-right m-t-sm text-sm"></i>
    </a>
    <div class="clear">
     <div>
      <a href="">Amanda Conlan</a>
     </div>
     <small class="text-muted">about 2 hours ago</small>
    </div>
   </li>
   <li class="list-group-item" ng-click="showChatDetails=true">
    <span class="pull-left thumb-sm m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
    </span>
    <a href class="text-muted">
     <i class="fa fa-comment-o pull-right m-t-sm text-sm"></i>
    </a>
    <div class="clear">
     <div>
      <a href="">Dan Doorack</a>
     </div>
     <small class="text-muted">3 days ago</small>
    </div>
   </li>
   <li class="list-group-item" ng-click="showChatDetails=true">
    <span class="pull-left thumb-sm m-r">
     <img src="img/a1.jpg" alt="..." class="img-circle">
    </span>
    <a href class="text-muted">
     <i class="fa fa-comment-o pull-right m-t-sm text-sm"></i>
    </a>
    <div class="clear">
     <div>
      <a href="">Lauren Taylor</a>
     </div>
     <small class="text-muted">about 2 minutes ago</small>
    </div>
   </li>
  </ul>
 </div>
 <div class="wrapper-md" ng-show="showChatDetails">
  <div class="vbox">
   <div class="wrapper b-b b-t b-light m-b">
    <a href class="pull-right text-muted text-md" ng-click="showChatDetails=false">
     <i class="icon-close"></i>
    </a>
    Chat
   </div>
   <div class="row-row">
    <div class="cell">
     <div class="cell-inner padder">
      <!-- chat list -->
      <div class="m-b">
       <a href class="pull-left thumb-xs avatar">
        <img src="img/a1.jpg" alt="...">
       </a>
       <div class="clear">
        <div class="pos-rlt wrapper-sm b b-light r m-l-sm">
         <span class="arrow left pull-up"></span>
         <p class="m-b-none">Hi John, What's up...</p>
        </div>
        <small class="text-muted m-l-sm">
         <i class="fa fa-ok text-success"></i>
         2 minutes ago
        </small>
       </div>
      </div>
      <div class="m-b">
       <a href class="pull-right thumb-xs avatar">
        <img src="img/a1.jpg" class="img-circle" alt="...">
       </a>
       <div class="clear">
        <div class="pos-rlt wrapper-sm bg-light r m-r-sm">
         <span class="arrow right pull-up arrow-light"></span>
         <p class="m-b-none">Lorem ipsum dolor :)</p>
        </div>
        <small class="text-muted">1 minutes ago</small>
       </div>
      </div>
      <div class="m-b">
       <a href class="pull-left thumb-xs avatar">
        <img src="img/a1.jpg" alt="...">
       </a>
       <div class="clear">
        <div class="pos-rlt wrapper-sm b b-light r m-l-sm">
         <span class="arrow left pull-up"></span>
         <p class="m-b-none">Great!</p>
        </div>
        <small class="text-muted m-l-sm">
         <i class="fa fa-ok text-success"></i>
         Just Now
        </small>
       </div>
      </div>
      <!-- / chat list -->
     </div>
    </div>
   </div>
   <div class="wrapper m-t b-t b-light">
    <form class="m-b-none">
     <div class="input-group">
      <input type="text" class="form-control" placeholder="Say something">
      <span class="input-group-btn">
       <button class="btn btn-default" type="button">SEND</button>
      </span>
     </div>
    </form>
   </div>
  </div>
 </div>
 </tab> </tabset>
</div>
<!-- / right col -->
