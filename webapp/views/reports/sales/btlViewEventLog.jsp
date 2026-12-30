<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 12.5%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection">
		
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n" style="padding-top: 1%;padding-bottom: 1%;">
<div class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 18px;">
Event Log Details
  </div>
<div class="col-md-7 text-right padding-right-0">
   <div class="row" style="padding-right: 3%;">
    <div class="col-md-6 p-r-3">
</div>
<div class="col-md-6  p-l-0">
    
    </div>
    </div>
    </div>
</div>
</div>

<div class="wrapper-md">
	<div class="panel-body float-left padding-10" style="width: 100%;margin-top: 3%;">
			<div class="table-responsive" style="border: 1px solid #CCC;">
			    <table class="table table-striped b-t b-light" style="width: 100%;">
			        <thead>
			            <tr style="background-color: #dae8f6;">
			                <th class="width_10 text-center">Action</th>
			               <!--  <th class="width_10 text-center">User ID</th> -->
			                <th class="width_15 text-center">User Name</th>
			                <th class="width_15 text-center">Modified Date</th>
			                <th class="width_50 text-center">Description of Changes</th>
			            </tr>
			        </thead>
			        <tbody ng-repeat="(trIndex, row) in eventList">
			            <tr>
			                <td class="text-center">
			                    <span class="label label-info" ng-bind="row.action"></span>
			                </td>
			                
			               <!--  <td class="text-center" ng-bind="row.modifiedBy"></td> -->
			                
			                <td class="text-center">
			                    <span class="font-bold" ng-bind="row.empName"></span>
			                </td>
			                
			                <td class="text-center" ng-bind="row.modifiedDate"></td>
			                
			                <td style="white-space: pre-wrap; text-align: left; font-family: monospace; font-size: 11px; padding: 8px !important; background-color: #fdfdfd;">
			                    <span ng-bind="row.logDescription"></span>
			                </td>
			            </tr>
			        </tbody>
			        <tbody ng-if="eventList.length == 0">
			            <tr>
			                <td colspan="5" class="text-center">No activity logs found for this vessel.</td>
			            </tr>
			        </tbody>
			    </table>
			</div>
			
		</div>
		<br>
		<br>
		<div class="model-footer" style="padding-left:42%" >
			<button class="btn btn-danger" align="center" ng-click="cancel()"><i class="fa fa-close"></i>Cancel</button>
		</div>
		
		<!-- end widget content -->
	</div>
</div>
</div>
