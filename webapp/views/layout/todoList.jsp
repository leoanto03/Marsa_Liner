<style>
.list-group{
cursor:pointer;
}
.todo-list.active{
  right: 10px !important; 
   top:58px !important;
}
.panel-body{
cursor:auto
}
.todo-list-body{
cursor:auto
}
.todo-list{
 position: fixed;
  top: -250px;
  right: -260px;
  z-index: 1060;
  width: 481px;
  min-width:450px;
  min-height:100px;
}
.todo-list .panel-heading
 {
	background: linear-gradient(#F2DD56, #F7E98D) !important;
	border-bottom:1px solid #333 !important;
  	color:#333 !important;
  	font-weight:bold;
  	text-align:center;
}
.todo-list .panel-headingNew
 {
	background: linear-gradient(#93F0D2, #80AC61) !important;
	border-bottom:2px solid #fff !important;
  	color:#f00 !important;
  	font-weight:bold;
  	text-align:center;
}
.todo-list .list-group-item{
  border:1px solid #333 !important;
  line-height: 2.428571 !important;
}
.todo-list .panel-body{
margin-top:5px !important;
border-top:1px !important;
}
 .ui-icon-gripsmall-diagonal-se{
    background-image: none;
}
 .todo-list .todo-list-body{
margin-top:5px !important;
border-top:1px !important;
}
.todo-list .panel-body,
.todo-list .todo-list-body,
.todo-list .list-group-item  {
	background: linear-gradient(#F2DD56, #F7E98D) !important;
  	color:#333 !important;
  	background-color:transparent !important;
}
.todo-list .panel-bodyNew,
.todo-list .todo-list-bodyNew,
.todo-list .list-group-item  {
	background: linear-gradient(#E7FFE5, #FFF3A4A3) !important;
  	color:#333 !important;
  	background-color:transparent !important;
}
.list-clck
{
text-decoration: underline;
cursor:pointer;
}
#todo-list .ngsb-wrap .ngsb-scrollbar{
  width: 6px !important;
  background:transparent;
}
</style>

<div id="todo-list" class="todo-list panel panel-default"  ng-controller="TodoCtrl" ng-style="style" style="border-color: white;">
<div ng-if="bunkerPOCheck==false || bunkerPOCount<11">
<div class="panel-heading">Todo List
<a class="pull-right padding-right-10" style="font-size: 16px;" ng-click="closeToDo();">&times; </a></div>
<div class="panel-body todo-list-body">

 <div class="list-group" ng-class="{'text-center':(rowCollectionToDO.length == 0)}">
	 <ul class="padding-0" style="max-height: 404px;overflow: auto;border-bottom: 1px solid #333;border-radius: 0px 0px 23px 2px;" ng-if="rowCollectionToDO.length>0">
		<li class="list-none list-group-item p-l-5 p-t-0 p-r-0 p-b-0" ng-repeat="toData in rowCollectionToDO" 
		ng-click="showUser(toData)" style="border-bottom-width: 0px !important;"> 
		<label class="i-checks m-b-none" style="white-space: nowrap;">
            <input type="checkbox" name="post[]" ng-model="toData.isSelect">
             <i></i>
             {{toData.mailSubject}}
           </label>
           </li>
	</ul>
	<label class="control-label" ng-if="rowCollectionToDO.length==0">No Task Scheduled.</label>
	<button class="btn btn-success-todo pull-right m-t-xs" type="submit" ng-if="rowCollectionToDO.length>0"  ng-click="saveAction(rowCollectionToDO)">
     	Done				</button>
  </div>
 </div> 
 </div>
 
 
<div ng-if="bunkerPOCheck==true && bunkerPOCount>10"> 
<div class="panel-headingNew"><h3 style="font-weight:bold;"> Alert !! Surveyor PO pending for Approval. <a class="pull-right padding-right-10" style="font-size: 16px;" ng-click="closeToDo();">&times; </a></h3></div>
<div class="panel-bodyNew todo-list-bodyNew">
   <div class="list-group" ng-class="{'text-center':(bunkerPOCount>10)}">
	<label class="control-label" ng-if="bunkerPOCheck==true && bunkerPOCount>10"><h4>{{bunkerPOMessage}}</h4></label>
	<label class="control-label" ng-if="bunkerPOCheck==true && bunkerPOCount>10"><h4>{{bunkerPOCount}} Bunker Surveyor Invoices pending for Approval !! </h4></label>
	<button class="btn btn-success-todo m-t-xs" type="submit" ng-if="bunkerPOCheck==true && bunkerPOCount>10"  ng-click="goToBunkerPOScreen()">Go to Approval</button>
  </div> 
 </div> 
 </div> 
 
</div>
