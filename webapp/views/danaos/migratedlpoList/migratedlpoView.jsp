<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		st-table="displayedCollection" st-safe-src="rowCollection">
		 <%@include file="/views/layout/panel-header-form.jsp"%>  
		<div class="panel-body">
			<!--  div divide-->
			<div class="row" style="border: 0px solid Red">
				<div class=" col-lg-12" style="border: 0px solid Red">
					<!--  First column -->
					<div class="col-lg-4" style="border: 0px solid green">
						<!-- P.O Number -->
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
									LPO No.  </label>
							</div>
							<div style="float: left; margin-top: 1px;">


								{{lpoCollection.lpoNo}}</div>
						</div>
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
								LPO Date </label>
							</div>
							<div style="float: left; margin-top: 0px;">
								{{lpoCollection.lpoDate}}</div>
						</div>


						<!--Vessel -->

						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
									Supplier </label>
							</div>
							<div style="float: left; margin-top: 0px;">


								{{lpoCollection.supplier}}</div>
						</div>

						<!--Delivery Port -->
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
									Currency </label>
							</div>
							<div style="float: left; margin-top: 1px;">

								{{lpoCollection.currency}}</div>
						</div>
						<!--Estimated Delivery Date -->
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
									Exchange Rate </label>
							</div>
							<div style="float: left; margin-top: 1px;">

								{{lpoCollection.exchangeRate}}</div>
						</div>

					</div>


					<!--  2nd column -->
					<div class="col-lg-4" style="border: 0px solid green">



						<!-- Payment Terms -->
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
									Amount </label>
							</div>
							<div style="float: left; margin-top: 1px;">

								{{lpoCollection.amount | number:3}}</div>
						</div>
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right">
									Amount(USD) </label>
							</div>
							<div style="float: left; margin-top: 1px;">


								{{lpoCollection.amountUsd | number:3}}</div>
						</div>

						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right"> Company 
									 </label>
							</div>
							<div style="float: left; margin-top: 1px;">


								{{lpoCollection.company}}</div>
						</div>
						<div class="form-group" style="border: 0px solid Red">
							<div class="col-md-4"
								style="border: 0px solid Red; text-align: right; clear: both">
								<label class="control-label bold"
									style="border: 0px solid Red; text-align: right"> Description 
									 </label>
							</div>
							<div style="float: left; margin-top: 1px;">


								{{lpoCollection.description}}</div>
						</div>
					</div></div></div>
					
			 <div class="row" style="border: 0px solid Red">
				<div class="table-responsive " style="border: 0px solid red">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red" style="border:0px solid red">
						<thead class="dataTables-Main-Head">
							<tr>
								<th st-sort="sub">Sl.No</th>
								<th st-sort="sub">SubGroupCode/Name</th>
								<th st-sort="accountCode">Account Code</th>
								<th st-sort="shortDetails">Short Details</th>
								<th st-sort="curr">Currency</th>
								<th st-sort="rate">Rate</th>
								<th st-sort="amount1">Amount</th>
								<th st-sort="amountUSD">Amount(USD)</th>
								<th st-sort="voyage">Vessel</th>
								<th st-sort="voyage">Voyage</th>
								<th st-sort="Service">Service</th>
						</thead>
						<tbody>
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objItem in displayedCollection" class="lpo_cls">
								<td class="sorting width_5">{{objItem.slNo}}</td>
								<td class="sorting width_15">{{objItem.subGrpAccCode}}/{{objItem.subGroupAccName}}</td>
								<td class="sorting width_28">{{objItem.accountHeadCode}}/{{objItem.accHeadName}}</td>
								<td class="sorting width_13">{{objItem.accDetails}}</td>
								<td class="sorting width_15">{{objItem.currency}}</td>
								<td class="sorting width_13 text-right">{{objItem.exchangeRate}}</td>
								<td class="sorting width_13 text-right">{{objItem.amt | number:2}}</td>
								<td class="sorting width_13 text-right">{{objItem.amtUsd | number:2}}</td>
								<td class="sorting width_13 text-right">{{objItem.vessel}}</td>
								<td class="sorting width_13 text-right">{{objItem.voyage}}</td>
								<td class="sorting width_13 text-right">{{objItem.sector}}</td>
							</tr>
							<tr>
								<td colspan="6" class="wpr-text-bold bold" align="right">Total</td>
								<td class="sorting wpr-text-bold width_15 text-right bold">{{lpoCollection.totAmt | number:3}}</td>
								<td  class="sorting wpr-text-bold width_13 text-right bold" >{{lpoCollection.totAmtUsd | number:3}}</td>
							<td colspan="3"></td>
							</tr>

						</tbody>
					</table>

				</div>

			</div> 
            <div class="row">
               <div class="col-sm-12 col-md-12 col-lg-12">
                   <div class="content">
                     <div class="form-actions">
                  <div class="row">
                   <div class="col-md-12"> 
                   <button class="btn btn-success" ng-click="printLPO(lpoCollection.lpoNo)">
                      <i class="fa fa-save"></i> Print
                     </button>            
                    <button class="btn btn-danger" type="reset"
                     class="btn btn-success" ng-click="cancel()">
                     <i class="fa fa-close"></i> Cancel
                    </button>
                   </div>
                  </div>
                 </div><!-- /form-actions -->
                </div>
               </div>
              </div>
		</div></div>
	</div>