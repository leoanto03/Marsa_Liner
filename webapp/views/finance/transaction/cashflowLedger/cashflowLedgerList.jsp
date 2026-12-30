<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>

<!-- 		<div class="panel-body float-left padding-0"> -->
			<div class="panel panel-default">

			<div class="form-body form-horizontal">
			<br>
			
				<div class="row m-t-sm">

					<div class="col-sm-12 col-md-3 col-lg-3">
					
						
						<div class="form-group">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">From
										Date</label>
									<div class="col-md-7">

									<ng-bs3-datepicker data-ng-model="cashflowLedgerlist.fdate"
											id="fdate" name="fdate" form-name="toForm" />
									</div>
								</div>

							</fieldset>
						</div>
					</div>

		<div class="col-sm-12 col-md-3 col-lg-3 ">
					
						
						<div class="form-group">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">To
										Date</label>
									<div class="col-md-7">

									<ng-bs3-datepicker data-ng-model="cashflowLedgerlist.to"
											id="to" name="to" form-name="toForm" friendly-name="date"
											validation="required" />
									</div>
								</div>

							</fieldset>
						</div>
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3 ">
					
						
						<div class="form-group">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Supplier Name</label>
									<div class="col-md-7">
										<selectivity list="localtionList" id="vendorCode"
											name="vendorCode" property="cashflowLedgerlist.vendorCode"
											ng-model="cashflowLedgerlist.vendorCode"
											validation="required" friendly-name="Supplier"
											form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>

							</fieldset>
						</div>
					</div>
					
					</div>
</div>
					
					<div class="form-actions">
					         <div class="row">
					         <div class="col-sm-12 col-md-12 col-lg-12">
                   <button class="btn btn-success" type="button"
											ng-click="searchCash(cashflowLedgerlist)">
											<i class="fa fa-search"></i> Search
										</button> 
									
										<button class="btn btn-primary" type="button"
											ng-click="exportExcelCash(cashflowLedgerlist)">
											<i class="fa fa-download"></i> Export Excel
										</button>
										<a id="cashflowledger" href="" download=""></a>

					</div>
				
	</div>
					
				</div>
		<br>
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<th class="sorting width_15" st-sort="groupHeadCode">Ledger
								No</th>
							<th class="sorting width_15" st-sort="subGroupAcctCode">Ledger
								Date</th>
							<th class="sorting width_15" st-sort="subGrpAcctName">Supplier
								Name</th>
							<th class="sorting width_15" st-sort="subGrpAcctName">Expense
								Type</th>
							<th class="sorting width_15" st-sort="subGrpAcctName">Payment No
								</th>
							<th class="sorting width_15" st-sort="subGrpAcctName">Amount
								USD</th>

							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objGroupHeadItem in displayedCollection">
							<td class="sorting"><a
								ng-click="view(objGroupHeadItem.rowId)"> <span
									tooltip="{{objGroupHeadItem.cashflowlegderCode}}"
									class="tool-tip-span font-blue">{{objGroupHeadItem.cashflowlegderCode}}</span>
							</a></td>
							<td class="">{{objGroupHeadItem.legderDate}}</td>
							<td class="sorting">{{objGroupHeadItem.vendorName}}</td>
							<td class="sorting">{{objGroupHeadItem.expenseCode}}</td>
							<td class="sorting">{{objGroupHeadItem.voucherNo}}</td>
							
							<td class="sorting">{{objGroupHeadItem.amountUsd | number:2}}</td>
							<td class=" td-actions text-center"><span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRow(objGroupHeadItem.rowId)"></i>
							</span> <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(objGroupHeadItem.rowId)"></i>
							</span></td>
						</tr>
					</tbody>

				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>
