<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->
		<%@include file="/views/layout/panel-header.jsp"%>
		<!-- </div> -->








		<div class="form-body form-horizontal">
			<div class="row m-t-sm">

				<div class="col-sm-12 col-md-3 col-lg-3 ">

					<div class="form-group">
						<label class="col-md-5 control-label">Invoice Date </label>
						<div class="col-md-7">
							<div class="input-group input-append date" id="invoice_date">
							<input type="text" class="form-control input-sm"
								placeholder="dd/mm/yyyy" ng-model="invoiceDet.invoiceDate"
								name="invoiceDate" id="invoiceDate"> <span
								class="input-group-addon add-on"> <span
								class="glyphicon glyphicon-calendar"></span>
							</span>
						</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12 col-md-3 col-lg-3 ">
					<div class="form-group">
						<label class="col-md-5 control-label">Customer</label>
						<div class="col-md-7">
							<selectivity list="mloList" property="invoiceDet.customer"
							id="mloshortname_id" ng-model="invoiceDet.customer"></selectivity>

						</div>
					</div>

				</div>

				<div class="col-sm-12 col-md-6 col-lg-6">
					<div class="col-sm-2">
						<fieldset>
							<div class="form-group">
								<button class="btn btn-success" ng-click="getList(invoiceDet)"
								type="submit">Search</button>
							</div>
						</fieldset>
					</div>
				</div>
				
			</div>
		</div>


<!-- 

		<div class="col-sm-10 col-md-4 col-lg-4">
			<fieldset>
				<div class="form-group form-group-label-left">
					<label for="inputPassword" class="control-label col-md-5">Invoice
						Date </label>
					<div class="col-md-5">
						<div class="input-group input-append date" id="invoice_date">
							<input type="text" class="form-control input-sm"
								placeholder="dd/mm/yyyy" ng-model="invoiceDet.invoiceDate"
								name="invoiceDate" id="invoiceDate"> <span
								class="input-group-addon add-on"> <span
								class="glyphicon glyphicon-calendar"></span>
							</span>
						</div>
					</div>
				</div>



			</fieldset>
		</div>
		<div class="col-sm-10 col-md-4 col-lg-4">
			<fieldset>
				<div class="form-group form-group-label-left">
					<label for="inputPassword" class="control-label col-md-5">Customer</label>
					<div class="col-md-5">
						<selectivity list="mloList" property="invoiceDet.customer"
							id="mloshortname_id" ng-model="invoiceDet.customer"></selectivity>
					</div>
				</div>



			</fieldset>
		</div>

		<div class="col-sm-10 col-md-5 col-lg-5">
			<fieldset>
				<div class="form-group form-group-label-left">
					<div class="col-md-4 col-md-offset-0 control-label">
						<div class="col-md-5">
							<button class="btn btn-success" ng-click="getList(invoiceDet)"
								type="submit">Search</button>
						</div>
					</div>
				</div>
			</fieldset>
		</div> -->

		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_15" st-sort="groupHeadCode">Invoice
								No</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Invoice
								Dt.</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Cust.</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Payer</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Pol</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Pod</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">BL
								No</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Created
								BY</th>
							<th class="sorting width_15">Action</th>
							<!--  <td class="width_4">Print</td> -->
							<!-- <td class="width_1">Select <input type="checkbox" name="selectedTypes[]" ng-click="bulkSelect(displayCollection)"></td> -->
							<th class="sorting width_15"><label
								class="i-checks m-b-none"> <!--  <input type="checkbox" ng-model="objItem.checkalt"> -->
									<input type="checkbox" name="selectedTypes[]"
									ng-click="bulkSelect(displayCollection)"> <i></i>
							</label></th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">

							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>

							<td class="sorting width_5"><a
								href="#/invoice/invoiceview/{{objItem.invoiceNumber}}"> <span
									tooltip="{{objItem.invoiceNumbe}}"
									class="tool-tip-span font-blue"></span></a> {{objItem.invoiceNo}}</td>

							<td class="width_1">{{objItem.invoiceDate}}</td>
							<td class="width_1">{{objItem.mloCode}}</td>
							<td class="width_1">{{objItem.actualPayer}}</td>
							<td class="width_1">{{objItem.pol}}</td>
							<td class="width_1">{{objItem.pod}}</td>
							<td class="width_1">{{objItem.blno}}</td>
							<td class="width_1">{{objItem.createdBy}}</td>

							<td><select ng-model="objItem.printList"
								id="printSelect{{$index}}" ng-init="objItem.printList = 'both'">
									<option value="both">Both</option>
									<option value="usd">USD</option>
									<option value="local">Local</option>
							</select> &nbsp;&nbsp; <span
								data-ng-click="clickInvoiceFunction(objItem.invoiceNo,'both')"
								id="{{objItem.invoiceNo}}" class=" glyphicon glyphicon-print "
								style="cursor: pointer; color: gray;"></span></td>


							<td class="width_1 text-center"><label
								class="i-checks m-b-none"> <!--  <input type="checkbox" ng-model="objItem.checkalt"> -->
									<input type="checkbox" name="selectedTypes[]"
									ng-model="objItem.checkalt1"> <i></i>
							</label></td>
						<tr x-ng-show="showEmptyLabel">
							<td colspan="6">No Records Found</td>
						</tr>
						<!--        <td class="sorting">{{objGroupHeadItem.truckno}}</td> -->
						<!--        <td class="sorting">{{objGroupHeadItem.destination}}</td> -->
						<!--        <td class="sorting">{{objGroupHeadItem.driversname}}</td> -->

						<!--        <td class=" td-actions text-center"> -->
						<%--         <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
						<%--           <security:authorize access="hasRole('${form_code}_${modify}')">	<span> --%>
						<!--           <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objGroupHeadItem.taxId)"></i> -->
						<%--          </span></security:authorize> --%>
						<%--         </security:authorize> --%>
						<%--         <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
						<!--          <span> -->
						<!--           <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objGroupHeadItem)"></i> -->
						<!--          </span> -->
						<%--         </security:authorize> --%>
						<%--         <security:authorize access="hasRole('${form_code}_${print}')"> --%>
						<%--            </security:authorize> --%>
						<!--        </td> -->
						</tr>
					</tbody>

				</table>


				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<!-- Bulk Mail TEMPORARILY DISABLED - 2026-05-10 -
						     freight invoice mails went out with incorrect bank details
						     (Simamarine) and incorrect branding (WAVES). Mail trigger
						     commented out until the templates are corrected and a
						     send-time guard is added. To re-enable, simply remove this
						     comment block. -->
						<!--
						<button class="btn btn-success"
							ng-click="bulkMail(rowCollection)" type="submit">
							Bulk Mail</button>
						-->
					</div>
				</div>
			</div>
			<!-- end widget content -->
		</div>
	</div>