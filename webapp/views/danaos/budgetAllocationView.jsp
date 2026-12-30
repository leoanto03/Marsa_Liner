<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
			<form class="form-horizontal" name="CrewAllocationViewForm" role="form">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Vessel
								</label>
								<div class="col-md-5">
        							 {{budgetAllocation.vesselName}}
        						</div>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold">From Date
								</label>
								<div class="col-md-5">
        							 {{budgetAllocation.fromDate}}
        						</div>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-4 control-label padding-top-0 bold"> To Date
								</label>
								<div class="col-md-5">
        							{{budgetAllocation.toDate}} 
        						</div>
								</div>
							</div>
						</div>
					</div>
			</form>
	
     <div class="table-responsive " style="border:0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red" style="border:0px solid red">
     <thead class="dataTables-Main-Head">
      <tr>
         <th >Budget Code</th>
       <th>Budget Description </th>
      <th>Allocation Amount</th>
      <th>1st Quarter</th>
     <th>2nd Quarter</th>
      <th>3rd Quarter</th>
       <th>4th Quarter</th>
     
     </thead>
      <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in budgetAllocation.budgetAllocationDtlBeanList" class="lpo_cls">
               <td class=" width_15" >{{objItem.budgetCode}}</td>
               <td class=" width_28">{{objItem.budgetDesc}}</td>
               <td class=" width_13" align="right">{{objItem.allocatedAmount |  number:2}}</td>
               <td class=" width_13" align="right">{{objItem.firstQuarterAmount | number:2}}</td>
               <td class=" width_13" align="right">{{objItem.secondQuarterAmount |  number:2}}</td>
               <td class=" width_13" align="right">{{objItem.thirdQuarterAmount |  number:2}}</td>
               <td class=" width_13" align="right">{{objItem.fourthQuarterAmount |  number:2}}</td>
       </tr>
      		 <tr>
               <td colspan="2" align="right" class="wpr-text-bold">Total</td>
               <td class=" width_13 wpr-text-bold"  align="right">{{budgetAllocation.allocatedTotalAmount | number:2}}</td>
               <td class=" width_13 wpr-text-bold" align="right">{{budgetAllocation.firstQuarterAmount  | number:2}}</td>
               <td class=" width_13 wpr-text-bold" align="right">{{budgetAllocation.secondQuarterAmount  | number:2}}</td>
               <td class=" width_13 wpr-text-bold" align="right">{{budgetAllocation.thirdQuarterAmount | number:2}}</td>
               <td class=" width_13 wpr-text-bold" align="right">{{budgetAllocation.fourthQuarterAmount  | number:2}}</td>
            </tr>
       </tbody>
    </table>
    </div>
    
    <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content">
              <div class="form-actions">
           <div class="row">
            <div class="col-md-12">             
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
    </div>
</div>
</div>