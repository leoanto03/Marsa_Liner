<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="vesselTypeForm" novalidate>
			<div class="panel-body padding-0">
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollectionVType">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
         	<th class="sorting" st-sort="fromDate">From Date</th>
       		<th class="sorting" st-sort="toDate">To Date</th>
         	<th class="sorting" st-sort="type">Type Of Operation</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
        <td> {{objItem.fromDate}} </td>
        <td> {{objItem.toDate}} </td>
        <td>{{objItem.isFlag}}</td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
  </div>
  
  </div>

		</form>

	</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancelPopup()">
							<i class="fa fa-close"></i> Cancel
						</button>
	</div>
	</div>
	</div>
</div>

