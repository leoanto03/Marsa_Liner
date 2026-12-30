<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="accountSettledInvoicesForm" class="form-horizontal">
						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-5">
								<fieldset>
									<div class="form-group">
										<label class="col-md-6 control-label"> Payer</label>
										<div class="col-md-6">
											<selectivity list="mloList"
												property="accountSettledInvoices.mloCode" id="mloCode"
												object="mloCode"> </selectivity>
										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-6">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="tb_fromDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="accountSettledInvoices.fromDate" name="fromDate"
													id="fromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-6">
											<selectivity list="companyList"
												property="accountSettledInvoices.companyCode"
												id="companyCode" object="companyCode"> </selectivity>
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-12 col-lg-5">
								<fieldset>

									<div class="form-group">
										<label class="col-md-6 control-label"> Invoice </label>
										<div class="col-md-6">
											<!-- <selectivity list="invoiceList"
												property="accountSettledInvoices.invoice" id="invoice"
												object="invoice"> </selectivity> -->
												
												     <div id="invoice" class="selectivity-input example-input selectivity-slot invoice" ><input type="text" class="input-sm selectivity-single-select-input"  property="accountSettledInvoices.invoice" ng-model="accountSettledInvoices.invoice"></div>  
												
										</div>
									</div>





									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-6">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="tb_toDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="accountSettledInvoices.toDate" name="toDate"
													id="toDate"> <span class="input-group-addon add-on">
													<span class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-6 control-label"> Posted by </label>
										<div class="col-md-6">
											<selectivity list="userList"
												property="accountSettledInvoices.postedBy" id="postesBy"
												object="postesBy"> </selectivity>
										</div>
									</div>


								</fieldset>
							</div>
						</div>

						<a id="AccountSettledPayerWiseExport" style="display: none"
							href="filePath/AccountSettledPayerWise.xlsx"
							download="AccountSettledPayerWise.xlsx"></a> <a
							id="AccountSettledInvoicesExport" style="display: none"
							href="filePath/AccountSettledInvoices.xlsx"
							download="AccountSettledInvoices.xlsx"></a> <a
							id="AgentCollectionExport" style="display: none"
							href="filePath/AgentCollection.xlsx"
							download="AgentCollection.xlsx"></a>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<security:authorize access="hasRole('${form_code}_${view}')">
										<button class="btn btn-success"
											ng-click="ViewaccountSettledPayerReport()">
											<i class="fa fa-search"></i>Payer Wise
										</button>
									</security:authorize>


									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary"
											ng-click="exportaccountSettledPayerwiseExcel()">
											<i class="fa fa-search"></i>Payer Wise - Export Excel
										</button>
									</security:authorize> 

									<security:authorize access="hasRole('${form_code}_${view}')">
										<button class="btn btn-success"
										ng-click="ViewaccountSettledInvoicesReport()">
										
											<i class="fa fa-search"></i>View Report
										</button>
									</security:authorize>
								<security:authorize access="hasRole('${form_code}_${view}')">
										<button class="btn btn-primary"
										ng-click="report()">
										<i class="fa fa-search"></i>
            								Bulk Print
           								</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary"
											ng-click="exportaccountSettledInvoicesExcel()">
											<i class="fa fa-search"></i>Export Excel
										</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${view}')">
										<button class="btn btn-success"
											ng-click="ViewaccountSettledInvoicesReportag()">
											<i class="fa fa-search"></i>Agent Collection - View Report
										</button>
									</security:authorize>


									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary"
											ng-click="exportaccountSettledInvoicesExcelag()">
											<i class="fa fa-search"></i>Agent Collection - Export Excel
										</button>
									</security:authorize>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
								</div>
							</div>
						</div>
						<br>
						
					
						<div class="row" ng-if="rowCollection.length > 0">
						
					<div class="row"> <!-- ng-if ="isBulkMail" --> 
         					<div class="col-sm-12 col-md-4 col-lg-4" >
								<fieldset>
									<div class="form-group" ng-if="isbulkprint">
										<label class="col-md-5 control-label"> Invoice Type
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="invoiceTypeList" property="accountSettledInvoices.invoiceType" id="invoiceType" ng-model="accountSettledInvoices.invoiceType" object="invoiceType"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							
							
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group" ng-if="isbulkprint">
										<label class="col-md-5 control-label"> Invoice
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											 <select id="txtInvoice" multiple="multiple" name="multiselect[]" ng-model="accountSettledInvoices.docNo"
											 ng-options="option.text for option in invoiceListbulk" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in invoiceListbulk" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							
         					<div class="col-sm-12 col-md-4 col-lg-4"  ng-if="isbulkprint">
								<fieldset>
									<div class="form-group">
										<button class="btn btn-success" ng-click="bulkPrint()">
            								Bulk Print
           								</button>
									</div>
								</fieldset>
							</div>
							
							
							
					</div>
							<div class="col-xs-12">


								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection" st-safe-src="rowCollection">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div>
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr>
														<th class="sorting width_15" st-sort="mloCode">Payer</th>
														<th class="sorting width_8" st-sort="docNo">Transac
															No</th>
														<th class="sorting width_8" st-sort="docDate">Transac
															Dt</th>
														<th class="sorting width_8" st-sort="recNo">Receipt
															No</th>
														<th class="sorting width_8" st-sort="recDt">Receipt
															Dt</th>
														<th class="sorting width_8" st-sort="chqNo">Cheque No</th>
														<th class="sorting width_8" st-sort="chqDt">Cheque Dt</th>
														<th class="sorting width_8" st-sort="localAmt">TC
															Amount</th>
														<th class="sorting width_8" st-sort="usdAmt">BC
															Amount</th>
														<th class="sorting width_8" st-sort="usdAmtAed">Local
															Amount AED</th>
														<th class="sorting width_12" st-sort="usdAmt">Posted
															BY</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="accountSettledInvoices in displayedCollection">
														<!-- data-ng-click="CheckboxSelect({{$index}})" -->
														<td>{{accountSettledInvoices.mloCode }}</td>
														<td>{{accountSettledInvoices.docNo}}</td>
														<td>{{accountSettledInvoices.docDate}}</td>
														<td>{{accountSettledInvoices.recNo}}</td>
														<td>{{accountSettledInvoices.recDt}}</td>
														<td>{{accountSettledInvoices.chqNo}}</td>
														<td>{{accountSettledInvoices.chqDt}}</td>
														<td>{{accountSettledInvoices.localAmt | number:2}}</td>
														<td>{{accountSettledInvoices.usdAmt | number:2}}</td>
														<td>{{accountSettledInvoices.localAmtAed | number:2}}</td>
														<td>{{accountSettledInvoices.postedName}}</td>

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
						</div>

						<div class="row" ng-if="rowCollectionAg.length > 0">
							<div class="col-xs-12">
								<div class="panel panel-default panel-default-list"
									st-table="displayedCollectionAg" st-safe-src="rowCollectionAg">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div>
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr>
														<th class="sorting width_15" st-sort="mloCode">Payer</th>
														<!-- 														<th class="sorting width_8" st-sort="docNo">Transac No</th> -->
														<!-- 														<th class="sorting width_8" st-sort="docDate">Transac Dt</th> -->
														<th class="sorting width_8" st-sort="recNo">Receipt
															No</th>
														<th class="sorting width_8" st-sort="recDt">Receipt
															Dt</th>
														<th class="sorting width_8" st-sort="chqNo">Cheque No</th>
														<th class="sorting width_8" st-sort="chqDt">Cheque Dt</th>
														<th class="sorting width_8" st-sort="localAmt">TC
															Amount</th>
														<th class="sorting width_8" st-sort="usdAmt">BC
															Amount</th>
														<th class="sorting width_8" st-sort="usdAmt">Posted
															BY</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="accountSettledInvoicesAg in displayedCollectionAg">
														<!-- 														data-ng-click="CheckboxSelect({{$index}})"> -->

														<td>{{accountSettledInvoicesAg.mloCode}}</td>
														<!-- 														<td>{{accountSettledInvoices.docNo}}</td> -->
														<!-- 														<td>{{accountSettledInvoices.docDate}}</td> -->
														<td>{{accountSettledInvoicesAg.recNo}}</td>
														<td>{{accountSettledInvoicesAg.recDt}}</td>
														<td>{{accountSettledInvoicesAg.chqNo}}</td>
														<td>{{accountSettledInvoicesAg.chqDt}}</td>
														<td>{{accountSettledInvoicesAg.localAmt | number:2}}</td>
														<td>{{accountSettledInvoicesAg.usdAmt | number:2}}</td>
														<td>{{accountSettledInvoicesAg.postedName}}</td>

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
						</div>






						<div class="row" ng-if="rowCollection1.length > 0">
							<div class="col-xs-12">
								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection1" st-safe-src="rowCollection1">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div>
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr>
														<th class="sorting width_15" st-sort="mloCode">Payer Code</th>
														<th class="sorting width_15" st-sort="mloName">Payer
															Name</th>


														
														<th class="sorting width_8" st-sort="usdAmt">BC
															Amount</th>
														<th class="sorting width_8" st-sort="usdAmtAed">BC
															Amount AED</th>

													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="accountSettledInvoicess in displayedCollection1">
														<!-- data-ng-click="CheckboxSelect({{$index}})" -->

														<td>{{accountSettledInvoicess.payerCode}}</td>
														<td>{{accountSettledInvoicess.mloName}}</td>
														<td>{{accountSettledInvoicess.usdAmt | number:2}}</td>
														<td>{{accountSettledInvoicess.usdAmtAed | number:2}}</td>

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
						</div>











					</form>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>