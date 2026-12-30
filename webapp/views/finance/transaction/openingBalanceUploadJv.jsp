<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="accountingyearcloseForm"
				ng-submit="save(accountingyearcloseForm)"
				novalidate>
				
				
				
				<div class="row">
					<div class="col-sm-6 col-md-6 col-lg-6 col-lg-offset-3">
						<fieldset>
 						<div class="form-group">
					        				<label class="col-md-5 control-label"> <spring:message
			              			code="label.company.name"></spring:message>Company <spring:message
					              			code="label.asterisk.symbol"></spring:message><span style="color: red;">*</span></label>
					        				<div class="col-md-3">
						        				<selectivity list="companyList" property="accountingYearClose.companyId" id="hospital"
						        				ng-model="accountingYearClose.companyId" name="hospital" form-name = "accountingyearcloseForm"
						        				validation="required" friendly-name="<spring:message
			              			code="label.company.name"></spring:message>"></selectivity>
											</div>
										</div>
           
							 
						<div class="form-group">
							<label for="inputPassword" class="control-label col-md-5">From Date
							<span style="color: red;">*</span></label>
							<div class="col-md-5">							
						   		<ng-bs3-datepicker data-ng-model="accountingYearClose.fromdate"
											name="fromdate" id="fromdate" form-name="openingBalanceForm"
											friendly-name="From Date" validation="required"/>
							</div>
	       				</div>
	       			
	       				
	       				<div class="form-group">
							<label for="inputPassword" class="control-label col-md-5">To Date <span style="color: red;">*</span></label>
							<div class="col-md-5">							
				    			<ng-bs3-datepicker data-ng-model="accountingYearClose.todate"
											name="todate" id="todate" form-name="openingBalanceForm"
											friendly-name="From Date" validation="required"/>
							</div>
	       				</div>
							
						
									

					</fieldset>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
						 <button class="btn btn-success" class="btn btn-success" type="button"  data-ng-click="submit(accountingyearcloseForm)" data-ng-if="!accountingYearClose.isEdit" >
            <i class="fa fa-save"></i>
            Search
           </button>
          
        <!--      <button class="btn btn-success" class="btn btn-success" type="button" c"
					data-ng-if="accountingYearClose.isEdit" >
        <i class="fa fa-save"></i>
       Update
       </button>  -->
       
           <button class="btn btn-success" type="button" data-ng-click="update(accountingyearcloseForm)" data-ng-if="accountingYearClose.isEdit">
								<i class="class="fa fa-save"></i> Update 
							</button>
	
							
							<button class="btn btn-info" type="reset" ng-click="reset()" data-ng-if="!accountingYearClose.isEdit">
								<i class="fa fa-undo"></i> Reset 
							</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="row"  st-table="displayedCollection" st-safe-src="rowCollection1">
					<div class="col-md-12">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
							<th class="sorting width_2" st-sort="servicePartnerCode">Account Head Code</th>
						
						   <th class="sorting width_2" st-sort="servicePartnerCode">Account Head Name</th>
						
							<th class="sorting width_5" st-sort="servicePartnerLedgerName">Credit</th>
							<th class="sorting width_5" st-sort="servicePartnerLedgerName">Debit</th>
							
							<th class="sorting width_3" st-sort="country">Customer/Vendor</th>
							<th class="sorting width_3" st-sort="branchName">Company Name</th>
						</tr>
								</thead>

								<tbody>
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in displayedCollection">
										<!-- <td class="sorting width_15" ng-bind="objItem.subgroupcode"></td> -->
										<td class="sorting width_20" ng-bind="objItem.accountHead"></td>
										<td class="sorting width_20" ng-bind="objItem.accountHeadName"></td>
										<td class="sorting width_20" ng-bind="objItem.credit"></td>
										<td class="sorting width_20" ng-bind="objItem.debit"></td>
										<td class="sorting width_20" ng-bind="objItem.customerName"></td>
										<td class="sorting width_20" ng-bind="objItem.companyName"></td>
										<!-- <td class="sorting width_20" ng-bind="objItem.localcredit"></td>
										<td class="sorting width_20" ng-bind="objItem.localbalance"></td> -->
 
								</tbody>
							</table>
							
						</div>
						
					</div>
				</div>
				

</div>
</article>
</div>
</section>
</div>

<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								class="btn btn-success"
								ng-click="generateJv(rowCollection1)">
								<i class="fa fa-save"></i> Generate JV

							</button>
							
						</div>
					</div>
				</div>
