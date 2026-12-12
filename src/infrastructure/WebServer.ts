export interface WebServer {
  start(port: number): Promise<void>;
  stop(): Promise<void>;
  getApp(): unknown;
}
