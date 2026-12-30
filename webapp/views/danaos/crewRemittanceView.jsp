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
        							 {{rowCrewCollection.vessel}}
        						</div>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Date
								</label>
								<div class="col-md-5">
        							 {{rowCrewCollection.dateCrew}}
        						</div>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-4 control-label padding-top-0 bold"> Period / Year
								</label>
								<div class="col-md-5">
        							{{rowCrewCollection.period}} / {{rowCrewCollection.yearCrew}}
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
         <th>Sender</th>
       <th>Receiver</th>
      <th>Allot Type</th>
      <th>Currency</th>
       <th>Amount</th>
     </thead>
      <tbody>
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="lpo_cls">
         <td class="sorting width_15">{{objItem.fName}}<br>{{objItem.lName}}<br>{{objItem.personCode}}<br>{{objItem.designation}}<br>{{objItem.currency}}</td>
          <td class="sorting width_15">{{objItem.bank}}<br>{{objItem.branch}}<br>{{objItem.beneficiary}}<br>{{objItem.accNo}}<br>{{objItem.iBan}}<br>{{objItem.payingBank}}</td>
           <td class="sorting width_15">{{objItem.allotType}}</td>
          <td class="sorting width_15">{{objItem.currency}}</td>
          <td class="sorting width_13 text-right">{{objItem.amount | number:2}}</td>
       </tr>
      		 <tr>
               <td colspan="4" align="right" class="bold">Total</td>
               <td class="sorting width_13 text-right bold">{{rowCrewCollection.totalAmt | number:2}}</td>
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