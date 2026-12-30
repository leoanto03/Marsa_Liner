<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
			<form class="form-horizontal" name="CrewAllocationViewForm" role="form">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-3  col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Vessel
								</label>
								<div class="col-md-5">
        							 {{rowCrewCollection.vessel}}
        						</div>
								</div>
							</div>
							<div class="col-sm-3  col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-5 control-label padding-top-0 bold"> Crew Allot Date
								</label>
								<div class="col-md-5">
        							 {{rowCrewCollection.dateCrew}}
        						</div>
                                <!-- <div class="col-md-5" >
                                  <div class="input-group input-append date" id="dp_crew_date">
                                    <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="rowCrewCollection.dateCrew" name="dateCrew" id="dateCrew"
                                     validation="required" friendly-name="Date"> <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span>
                                    </span>
                                  </div>
                                </div> -->
								</div>
							</div>
							<div class="col-sm-3  col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-4 control-label padding-top-0 bold"> Period / Year
								</label>
								<div class="col-md-5">
        							{{rowCrewCollection.period}} / {{rowCrewCollection.yearCrew}}
        						</div>
								</div>
							</div>
       
                             <div class="col-sm-3  col-md-3 col-lg-3">
                             <div class="form-group">
                              <label class="col-md-3 control-label padding-top-0 bold"> Approve Date
                              </label>
                              <!-- <div class="col-md-5">
                                      {{rowCrewCollection.dateCrew}}
                                    </div> -->
                                                      <div class="col-md-8" >
                                                        <div class="input-group input-append date" id="dp_crew_date">
                                                          <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="rowCrewCollection.crewAllocDate" name="crewAllocDate" id="crewAllocDate"
                                                           validation="required" friendly-name="Date"> <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span>
                                                          </span>
                                                        </div>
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
         <th>Crew Name</th>
       <th>Crew Account</th>
      <th>Allocation Date</th>
      <th>Allocation Type</th>
     <th>Country</th>
      <th>Currency</th>
       <th>Amount</th>
     </thead>
      <tbody>
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="lpo_cls">
         <td class="sorting width_15">{{objItem.crewName}}</td>
          <td class="sorting width_15">{{objItem.accountNo}}</td>
          <td class="sorting width_15">{{objItem.allocationDate}}</td>
           <td class="sorting width_15">{{objItem.allocationType}}</td>
          <td class="sorting width_15">{{objItem.country}}</td>
          <td class="sorting width_15">{{objItem.currency}}</td>
          <td class="sorting width_13 text-right">{{objItem.amount | number:2}}</td>
       </tr>
      		 <tr>
               <td colspan="6" align="right" class="bold">Total</td>
               <td class="sorting width_13 bold text-right">{{rowCrewCollection.totalAmt | number:2}}</td>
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
            <button ng-model="approve" class="btn btn-success"   ng-if="operation=='approve'" 
               class="btn btn-success" ng-click="approve()">
               <i class="fa fa-save"></i>
                Approve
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
    </div>
</div>
</div>