<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.selectivity-backdrop {
    background: transparent;
    position: fixed;
    z-index: 0;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <div class="panel-body">
   <form class="form-horizontal" >
<div id="search-list" class="chat-screen panel panel-default" ng-controller="SearchScreenCtrl">
	<div class="form-group">
        <div class="col-md-12">
     <div id="screenId" class="selectivity-input example-input selectivity-slot goScreen" ><input type="text" class="input-sm selectivity-single-select-input" nextvalue="poliso_id"></div>  
        </div>
       </div>
</div>
</form>
</div>
</div>
</div>

