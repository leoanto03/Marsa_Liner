<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="dfExcessLoadingReportForm" >

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
						<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-2 control-label ">Sector</label>
								<div class="col-md-6">
									<selectivity list="sectorList"
										property="dfexLoading.sectorid" id="sectorid"></selectivity>
								</div>
							</div>
						
<!-- 							<div class="form-group form-group-label-left"> -->
<!-- 								<label class="col-md-4 col-md-offset-2 control-label">POL</label> -->
<!-- 								<div class="col-md-6"> -->
<!-- 									<selectivity list="voyagePolList" -->
<!-- 										property="dfexLoading.pol" name="pol"></selectivity> -->
<!-- 								</div> -->

<!-- 							</div> -->

							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-2 control-label">Customer</label>
								<div class="col-md-6">
									<selectivity list="mloList" property="dfexLoading.mlo"
										name="mlo"></selectivity>
								</div>

							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
						<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-0 control-label ">Vessel</label>
								<div class="col-md-6">
									<selectivity list="vesselList"
										property="dfexLoading.vessel" id="vesselId"></selectivity>
								</div>
							</div>
							
							<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-0 control-label">From Date</label>
							<div class="col-md-6">
						               <div class="input-group input-append date" id="tdr_fromDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="dfexLoading.fromDate" name="fromDate" id="fromDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						          </div>
						</div>
							
							<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-0 control-label">Sailing Date</label>
							<div class="col-md-6">
						               <div class="input-group input-append date" id="tdr_sailDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="dfexLoading.sailDate" name="sailDate" id="sailDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						          </div>
						</div>

						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
						<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-0 control-label"
									style="margin-left: -13%;">Voyage</label>
								<div class="col-md-6">
									<selectivity list="voyageList"
										property="dfexLoading.voyageid" id="voyageNo"></selectivity>
								</div>
							</div>
							
							<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-0 control-label" style="margin-left: -13%;">To Date</label>
							<div class="col-md-6">
						               <div class="input-group input-append date" id="tdr_toDate">
						          		<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
						          									ng-model="dfexLoading.toDate" name="toDate" id="toDate">
									 	<span class="input-group-addon add-on">
						     				<span class="glyphicon glyphicon-calendar"></span>
										</span>
						  			  </div>
						          </div>
						</div>
						
						<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-0 control-label"
									style="margin-left: -13%;">Week</label>
								<div class="col-md-6">
											<selectivity list="weekList"
												property="dfexLoading.week" name="weekName"
												ng-model="dfexLoading.week"></selectivity>
										</div>
									</div>
						
<!-- 						<div class="form-group form-group-label-left"> -->
<!-- 							<label class="col-md-4 col-md-offset-0 control-label" style="margin-left: -13%;">Invoiced -->
<!-- 							</label> -->
<!-- 							<div class="col-md-6" style="margin-top: 1%;"> -->
<!-- 								<div class="radio radio-inline" style="padding-left: 0px;"> -->
<!-- 									<label class="i-checks"> <input type="radio" -->
<!-- 										class="radiobox style-0" name="invoiced" -->
<!-- 										ng-disabled="disabled" -->
<!-- 										ng_model="dfexLoading.invoiced" value="Y"> <i></i> -->
<!-- 										Yes -->
<!-- 									</label> -->
<!-- 								</div> -->
<!-- 								<div class="radio  radio-inline"> -->
<!-- 									<label class="i-checks"> <input type="radio" -->
<!-- 										class="radiobox style-0" name="invoiced" -->
<!-- 										ng-disabled="disabled" -->
<!-- 										ng_model="dfexLoading.invoiced" value="N" -->
<!-- 										checked="checked" name="gear"> <i></i> No -->
<!-- 									</label> -->
<!-- 								</div> -->
<!-- 							</div> -->
<!-- 						</div> -->

						</fieldset>
					</div>
					
				</div>
				
				 <div class="form-actions">
		         <div class="row">
		          <div class="col-md-11 ">
		           	<button class="btn btn-success" ng-click="viewReport(dfexLoading)">
		            	<i class="fa fa-search"></i>View
		           	</button>
		           	<button class="btn btn-primary type="button"
						data-ng-click="viewApprovedList()">
						Approved List
					</button>
					<button class="btn btn-primary type="button"
						data-ng-click="viewBOXList()">
						BOX Loadings
					</button>
<!-- 		           	<button class="btn btn-primary" ng-click="exportdfReport(dfexLoading)"> -->
<!-- 		            	<i class="fa fa-search"></i>Export Excel -->
<!-- 		           	</button> -->
<!-- 		           	<a id="excelExportdfexLoading" style="display:none" ng-href={{dfexLoading.filePath}} download={{dfexLoading.fileName}}></a>				 -->
		           	<!--  <button class="btn btn-info" type="reset" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button> -->
		          </div>
		         </div>
		         <!-- <div class="form-body form-horizontal">
			<div class="row m-t-sm">				
				<div class="col-sm-12 col-md-12 col-lg-11 ">
					<button class="btn btn-primary pull-right" type="button"
						data-ng-click="viewApprovedList()">
						Approved List
					</button>
				</div>
			</div>
		</div> -->
		        </div>
		        
		        <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="searchList">
  
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
         	                                <th class="width_1 text-center">Vessel</th>
											<th class="width_7 text-center">Voyage</th>
                                            <th class="width_7 text-center">Sector</th>
											<th class="width_15 text-center">Sailing Date</th>
											<th class="width_7 text-center">Customer</th>
<!-- 											<th class="width_15 text-center">DF Teus</th> -->
<!-- 											<th class="width_7 text-center" ng-if="dfexLoading.invoiced == 'Y'">DF Quotation No.</th> -->
<!-- 											<th class="width_7 text-center" >Mty Teus</th> -->
<!-- 											<th class="width_7 text-center">Ldn Teus</th> -->
<!-- 											<th class="width_7 text-center" >Loaded Mty Teus</th> -->
<!-- 											<th class="width_7 text-center">Loaded Ldn Teus</th> -->
<!-- 											<th class="width_7 text-center">Excess Mty Teus</th> -->
<!-- 											<th class="width_7 text-center">Excess Ldn Teus</th> -->
<!-- 											<th class="width_7 text-center">Mty Rate</th> -->
<!-- 											<th class="width_7 text-center">Ldn Rate</th> -->
<!-- 											<th class="width_7 text-center">Excess Mty DF Amount</th> -->
<!-- 											<th class="width_7 text-center">Excess Ldn DF Amount</th> -->
<!-- 											<th class="width_7 text-center" ng-if="dfexLoading.invoiced == 'Y'">General Invoice No</th> -->
<!-- 											<th class="width_7 text-center" ng-if="dfexLoading.invoiced == 'Y'">Excess GI No</th> -->
											<th class="width_7 text-center">Action</th>
											
      </tr>
     </thead>
    
     <tbody class="dataTables-Main-Body">
<!--       <tr> -->
<!--       <td>MT Tues</td> -->
<!--       <td>LDN Tues</td> -->
<!--       </tr> -->
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
                                            
											<td class="text-center">{{objItem.vessel}}</td>
											<td class="text-center">{{objItem.voyageid}}</td>
											<td class="text-center">{{objItem.sectorid}}</td>
											<td class="text-center">{{objItem.dfsailingdate}}</td>
											<td class="text-center">{{objItem.customer}}</td>
<!-- 											<td class="text-center">{{objItem.df_teus}}</td> -->
<!-- 											<td class="text-center" ng-if="dfexLoading.invoiced == 'Y'">{{objItem.quotation_no}}</td> -->
<!-- 											<td class="text-right">{{objItem.mt_teus}}</td>   -->
<!-- 											<td class="text-right">{{objItem.df_teus}}</td>  -->
<!-- 											<td class="text-right">{{objItem.loadingMtyTeus}}</td>   -->
<!-- 											<td class="text-right">{{objItem.loadingladentues}}</td> -->
<!-- 											<td class="text-right">{{objItem.excessmtteus}}</td> -->
<!-- 											<td class="text-right">{{objItem.excessladenteus}}</td> -->
<!-- 											<td class="text-right">{{objItem.mtrate}}</td> -->
<!-- 											<td class="text-right">{{objItem.ladenrate}}</td> -->
<!-- 											<td class="text-right">{{objItem.excessmtdfamt}}</td> -->
<!-- 											<td class="text-right">{{objItem.excesslddfamt}}</td>     -->
<!-- 											<td class="text-right" ng-if="dfexLoading.invoiced == 'Y'">{{objItem.giInv}}</td> -->
<!-- 											<td class="text-right" ng-if="dfexLoading.invoiced == 'Y'">{{objItem.excessInv}}</td> -->
											<td class="text-right" >
											<span ng-if="!BoxFlag"><i class="fa fa-eye text-success text"  ng-click="view(objItem)"></i> </span>
											<span ng-if="BoxFlag"><i class="fa fa-eye text-success text"  ng-click="viewBOX(objItem)"></i> </span>
											<!-- 											 <span ng-if="objItem.quoteFlag" style="display: flex;justify-content: center;margin-top: 20%;">  -->
<!-- 											 <i class="fa fa-plus  text" data-ng-click="generateInvoice(objItem)" style="color: darkorange;"></i></span> -->
											</td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div>

			</form>
		</div>
	</div>
</div>
