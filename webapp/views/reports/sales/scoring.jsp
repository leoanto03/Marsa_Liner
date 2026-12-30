<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>MIS</a>
    </li>
    <li>
     <a>Management</a>
    </li>
    <li>
     <a>MLO Ranking</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form name="salesReportForm" class="form-horizontal" novalidate>
    <div class="page-header">
       <h4 class="text-center">
        <b>MLO RANKING</b>
       </h4>
      </div>
        <div class="row book-widget-row">
       <div class="col-sm-12 col-md-3 col-lg-3">
        <fieldset>
        
         <div class="form-group ">
          <label class="col-md-5 control-label">YEAR</label>
          <div class="col-md-7">
           <selectivity list="yearList" property="year" id="Year_id"></selectivity>
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">MONTH</label>
          <div class="col-md-7">
           <selectivity list="monthList" property="month" id="month_id"></selectivity>
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">CUSTOMER</label>
          <div class="col-md-7">
           <selectivity list="customerList" property="customer" id="customer_id"></selectivity>
          </div>
         </div>
        
        
        </fieldset>
       </div>
       <div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="datafunction()">Show</button>
							</div>
							</div>
       
       <div class="row book-widget-row">
       <div class="col-sm-12 col-md-1 col-lg-1"></div>
         <div class="col-sm-12 col-md-5 col-lg-5">
          <fieldset>
        
         <div class="form-group ">
          <label class="col-md-5 control-label">TEUS Ranking</label>
          <div class="col-md-7">
            <label class="col-md-12 text-right control-label">{{teusranking}}</label>
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">Total</label>
          <div class="col-md-7">
             <label class="col-md-12 text-right control-label">{{teustotal}}</label>
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">Income Ranking</label>
          <div class="col-md-7">
            <label class="col-md-12 text-right control-label">{{incomeranking}}</label>
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">Total</label>
          <div class="col-md-7">
             <label class="col-md-12 text-right control-label">{{incometotal}}</label>
          </div>
         </div>
         
          <div class="form-group ">
          <label class="col-md-5 control-label">Outstanding  Ranking</label>
          <div class="col-md-7">
            <label class="col-md-12 text-right control-label">{{outstandingranking}}</label>
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">Total</label>
          <div class="col-md-7">
             <label class="col-md-12 text-right control-label">{{outstandingtotal}}</label>
          </div>
         </div>
         
          <div class="form-group ">
          <label class="col-md-5 control-label">Outstanding More Than 30 Days</label>
          <div class="col-md-7">
           
          </div>
         </div>
          <div class="form-group ">
          <label class="col-md-5 control-label">Total</label>
          <div class="col-md-7">
             <label class="col-md-12 text-right control-label">{{outstandinmorethangtotal}}</label>
          </div>
         </div>
         
         
        </fieldset>
       </div>
       <div class="col-sm-12 col-md-5 col-lg-5">
        <div id="chartData"></div>
       </div>
       <div class="col-sm-12 col-md-1 col-lg-1"></div>
      </div>
      
      
      
   </form>
   </div>
   </div>
   </div>
   