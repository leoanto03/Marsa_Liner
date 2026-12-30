<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<style>
.button {
	background-color: #04AA6D; /* Green */
	border: none;
	color: black;
	padding: 10px;
	text-align: center;
	text-decoration: none;
	display: inline-block;
	font-size: 10px;
	margin: -4px 10px;
	cursor: pointer;
	border-radius: 50%;
}

.button2 {
	background-color: red; /* Green */
	border: none;
	color: black;
	padding: 10px;
	text-align: center;
	text-decoration: none;
	display: inline-block;
	font-size: 10px;
	margin: -4px 10px;
	cursor: pointer;
	border-radius: 50%;
}

.submit-btn {
	background: linear-gradient(to bottom right, #90ee90, #32cd32);
	border: 2px solid #228b22;
	color: black;
	padding: 2px 5px;
	border-radius: 50%;
	font-size: 10px;
	font-weight: bold;
	box-shadow: 0 0 8px #90ee90;
	cursor: pointer;
	transition: transform 0.2s ease;
}

.submit-btn i {
	margin-right: 5px;
}

.submit-btn:hover {
	transform: scale(1.05);
}

.submit1-btn {
	background: linear-gradient(to bottom right, #e2656b, #fd0814);
	border: 2px solid #880606;
	color: whitesmoke;
	padding: 2px 5px;
	border-radius: 50%;
	font-size: 10px;
	font-weight: bold;
	box-shadow: 0 0 8px #d5cbcb;
	cursor: pointer;
	transition: transform 0.2s ease;
}

.submit1-btn i {
	margin-right: 5px;
}

.submit1-btn:hover {
	transform: scale(1.05);
}

.green-icon {
	color: green;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div style="background-color: #33aaff; padding: 10px;">
			<ol class="breadcrumb inline-block"
				style="background-color: transparent; margin: 0; color: white;">
				<li style="color: white;"><a style="color: white;"><b>Finance</b></a></li>
				<li style="color: white;"><a style="color: white;"><b>Invoice</b></a></li>
				<li style="color: white;"><a style="color: white;"><b>E-Credit Note</b></a></li>
			</ol>
		</div>
		<div style="margin-left: 1200px; width: 20%;">
			<input type="text" st-search=""
				class="form-control input-sm p-tb-14 bg-white rounded padder"
				placeholder="Search">
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting" st-sort="sectorCode">Transaction No</th>
							<!-- <th class="sorting" st-sort="sectorName">Customer</th> -->
							<th class="sorting" st-sort="sectorName">Supplier</th>
							<th class="sorting" st-sort="sectorName">Transaction Date</th>
							<th class="sorting" st-sort="sectorName">Total Amount</th>
							<th class="sorting" st-sort="sectorName">Preprod UUID</th>
							<th class="sorting" st-sort="sectorName">Preprod Submission
								ID</th>
							<th class="sorting" st-sort="sectorName">Production UUID</th>
							<th class="sorting" st-sort="sectorName">Production
								Submission ID</th>
							<th class="sorting" st-sort="sectorName">Preprod portal</th>
							<th class="sorting" st-sort="sectorName">Production portal</th> 

						</tr>
					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="($index,objInvoiceLsit) in displayedCollection">
							<td class="width_1 text-center"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="selectedTypes" ng-model="objTranslationItem.check">
									<i></i>
							</label></td>
							<td><a
								href="#/transaction/creditnotehdr/view/{{objInvoiceLsit.creditNoteCode}}">
									<span tooltip="{{objInvoiceLsit.creditNoteCode}}"
									class="tool-tip-span font-blue"
									ng-bind="objInvoiceLsit.creditNoteCode"> </span>
							</a></td>



							<!-- <td>{{objInvoiceLsit.CustomerName}}</td> -->
							<td>{{objInvoiceLsit.mloName}}</td>
							<td>{{objInvoiceLsit.creditNoteDate}}</td>
							<td>{{objInvoiceLsit.creditAmount}}</td> 
							<td>{{objInvoiceLsit.uuid}}</td>
							<td>{{objInvoiceLsit.submissionUid}}</td>
							<td>{{objInvoiceLsit.produuid}}</td>
							<td>{{objInvoiceLsit.prodsubmissionUid}}</td>
							<td>

								<button class="submit-btn"
									ng-if="objInvoiceLsit.uuidcheck == 'N' || objInvoiceLsit.status == 'C'"
									title="Submit Invoice"
									ng-click="submitInvoice(objInvoiceLsit.creditNoteCode, $index, $event)">
									Submit</button>


								<div
									ng-if="objInvoiceLsit.uuidcheck == 'Y' && objInvoiceLsit.is72HoursPassed == 'N' && objInvoiceLsit.status != 'C'"
									style="display: flex; align-items: center; gap: 8px;">

									<button class="submit1-btn" title="Cancel Invoice"
										ng-click="cancelInvoice(objInvoiceLsit.uuid, $index, $event)">
										Cancel</button>
								</div>
								<div ng-if="objInvoiceLsit.is72HoursPassed == 'Y' && objInvoiceLsit.status != 'C'"
									style="display: flex; align-items: center; gap: 6px;">
									<i class="fa fa-check-circle" title="Invoice Submitted"
										style="color: green;" aria-hidden="true"></i> <span
										style="color: green;">Valid</span>
								</div>

								<div ng-if="objInvoiceLsit.status == 'C'"
									style="display: flex; align-items: center; gap: 6px;">
									<i class="fas fa-times-circle" title="Invoice Canceled"
										style="color: red;" aria-hidden="true"></i><span
										style="color: red;">Canceled</span>
								</div>
							</td>
							<td>
								<button class="submit-btn"
									ng-if="objInvoiceLsit.produuidcheck == 'N' || objInvoiceLsit.prodstatus == 'C'"
									title="Submit Invoice"
									ng-click="submitInvoiceProd(objInvoiceLsit.creditNoteCode, $index, $event)">
									Submit</button>
								<div
									ng-if="objInvoiceLsit.produuidcheck == 'Y' && objInvoiceLsit.is72HoursPassedProd == 'N' && objInvoiceLsit.prodstatus != 'C'"
									style="display: flex; align-items: center; gap: 8px;">

									<button class="submit1-btn" title="Cancel Invoice"
										ng-click="cancelInvoiceProd(objInvoiceLsit.produuid, $index, $event)">
										Cancel</button>
								</div>
								<div ng-if="objInvoiceLsit.is72HoursPassedProd == 'Y' && objInvoiceLsit.status != 'C'"
									style="display: flex; align-items: center; gap: 6px;">
									<i class="fa fa-check-circle" title="Invoice Submitted"
										style="color: green;" aria-hidden="true"></i> <span
										style="color: green;">Valid</span>
								</div>

								<div ng-if="objInvoiceLsit.prodstatus == 'C'"
									style="display: flex; align-items: center; gap: 6px;">
									<i class="fas fa-times-circle" title="Invoice Canceled"
										style="color: red;" aria-hidden="true"></i><span
										style="color: red;">Canceled</span>
								</div>
							</td> 
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>

	</div>
</div>