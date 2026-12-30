<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
 .table thead th {
        font-weight: 700; /* Bold header */
        background-color: #f4f4f4; /* Light background for better contrast */
        color: #333; /* Darker text for visibility */
        font-size: 14px;
        border-bottom: 2px solid #ccc;
        text-align: center;
        font-family: 'Montserrat', sans-serif;
    }

    .table tbody td {
        font-weight: 500; /* Slightly bolder than normal for body */
        color: #555; /* A bit lighter than header */
        font-size: 13px;
        vertical-align: middle;
        text-align: center;
        font-family: 'Open Sans', sans-serif;
    }

    .table-striped > tbody > tr:nth-of-type(odd) {
        background-color: #f9f9f9;
    }

    .table-hover tbody tr:hover {
        background-color: #eef5ff;
    }

    .table {
        border-collapse: collapse;
        width: 100%;
    }

    .table th,
    .table td {
        padding: 8px 12px;
    }
#over:hover {     
    font-weight: 15px;
    color: red;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">				
				<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="form-group ">
									<div class="col-sm-12 col-md-12 col-lg-12">
										<div class="col-md-3"></div>
										<div class="col-md-2">
											<selectivity list="portofSupplyList" property="supplierMonthlyFeedback.portCode"></selectivity>
										</div>
										<div class="col-md-2">
											<selectivity list="yearList" property="supplierMonthlyFeedback.yearId"></selectivity>
										</div>
								<div class="col-sm-5 col-md-5 col-lg-5">
									<div class="form-group">
										<button class="btn btn-success"
											data-ng-click="search(supplierMonthlyFeedback)" type="button">
											<i class="fa fa-search"></i>Search
										</button>
									</div>
								</div>
							</div>
								</div>
							</fieldset>
						</div>
			</div>
		</div>
		<div class="panel-body padding-0" style="font-size: smaller;">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_12 text-center" st-sort="supplierName">Supplier</th>
							<th class="sorting width_10 text-center" st-sort="jan_percent">January</th>
							<th class="sorting width_10 text-center" st-sort="feb_percent">February</th>
							<th class="sorting width_10 text-center" st-sort="mar_percent">March</th>
							<th class="sorting width_10 text-center" st-sort="apr_percent">April</th>
							<th class="sorting width_10 text-center" st-sort="may_percent">May</th>
							<th class="sorting width_10 text-center" st-sort="jun_percent">June</th>
							<th class="sorting width_10 text-center" st-sort="jul_percent">July</th>
							<th class="sorting width_10 text-center" st-sort="aug_percent">August</th>
							<th class="sorting width_10 text-center" st-sort="sep_percent">September</th>
							<th class="sorting width_10 text-center" st-sort="oct_percent">October</th>
							<th class="sorting width_10 text-center" st-sort="nov_percent">November</th>
							<th class="sorting width_10 text-center" st-sort="dec_percent">December</th>
						</tr>
					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(trIndex,objItem) in displayCollection"
							class="purchase_order_cls">
							<td class="width_5 text-center" ng-bind="objItem.supplierName"></td>
							<td class="width_4 text-center" ng-bind="objItem.jan_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.feb_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.mar_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.apr_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.may_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.jun_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.jul_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.aug_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.sep_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.oct_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.nov_percent"></td>
							<td class="width_4 text-center" ng-bind="objItem.dec_percent"></td>
						</tr>

						<tr x-ng-show="showEmptyLabel">
							<td colspan="9">No Records Found</td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<script type="text/ng-template" id="CancelPO">
<div class="modal-header">Are you to Cancel Purchase Order? </div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="yesCancelPo()">Yes</button>
			<button class="btn btn-danger" ng-click="noCancelPO()">No</button>
		</div>
 </script>