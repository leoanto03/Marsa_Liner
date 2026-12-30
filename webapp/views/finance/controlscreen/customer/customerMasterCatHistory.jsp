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
			name="customerBeanForm" novalidate>
			<div class="panel-body padding-0">
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollectionCatHistory">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
         	<th class="sorting" st-sort="bookingRequestNo">From Date</th>
       		<th class="sorting" st-sort="bookingDetailId">To Date</th>
         	<th class="sorting" st-sort="stackCode">MLO Category</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
        <td> {{objItem.fromDate}} </td>
        <td> {{objItem.toDate}} </td>
        <td>{{objItem.oldCategory}}</td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
  </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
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

